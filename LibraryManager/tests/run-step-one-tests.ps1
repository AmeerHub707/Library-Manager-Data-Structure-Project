$ErrorActionPreference = 'Stop'

$projectDir = Split-Path -Parent $PSScriptRoot
Push-Location $projectDir

try {
    Write-Host "Compiling project..."
    $sources = Get-ChildItem -Recurse -Path src -Filter *.java | ForEach-Object { $_.FullName }
    javac -encoding UTF-8 -d out $sources
    if ($LASTEXITCODE -ne 0) {
        throw "Compilation failed."
    }

    Write-Host "Running Step One UI test..."
    $inputText = @'
4
1
B101
978-1
Data Structures
Mark Allen
2
4
1
 B101 
978-2
Duplicate ID
Author
1
1
B102
978-1
Duplicate ISBN
Author
1
1
B103
978-3
Zero Copies
Author
0
1

978-4
Empty ID
Author
1
1
B104
978-5
Bad Copies
Author
abc
1
4
0
'@

    $uiOutput = $inputText | java "-Dfile.encoding=UTF-8" -cp out Main 2>&1
    if ($LASTEXITCODE -ne 0) {
        throw "UI test exited with code $LASTEXITCODE."
    }

    $uiText = $uiOutput -join "`n"
    $failures = 0

    $checks = @(
        @{ Name = 'Empty catalog message'; Pattern = 'No books in catalog\.'; Expected = 1 },
        @{ Name = 'Successful adds'; Pattern = 'Book added successfully\.'; Expected = 2 },
        @{ Name = 'Rejected invalid adds'; Pattern = 'Failed: check empty fields, duplicate ID/ISBN, or invalid copies\.'; Expected = 4 },
        @{ Name = 'Invalid copies retry message'; Pattern = 'Invalid number of copies\. Try again\.'; Expected = 1 },
        @{ Name = 'Catalog shows B101 twice'; Pattern = '\[1\] B101 \| 978-1 \| Data Structures \| Mark Allen \| copies=2/2'; Expected = 2 },
        @{ Name = 'Catalog shows B104 second'; Pattern = '\[2\] B104 \| 978-5 \| Bad Copies \| Author \| copies=1/1'; Expected = 1 },
        @{ Name = 'Clean exit message'; Pattern = 'Goodbye\.'; Expected = 1 }
    )

    foreach ($check in $checks) {
        $actual = ([regex]::Matches($uiText, $check.Pattern)).Count
        if ($actual -eq $check.Expected) {
            Write-Host "PASS: $($check.Name)"
        } else {
            Write-Host "FAIL: $($check.Name) (expected $($check.Expected), got $actual)"
            $failures++
        }
    }

    foreach ($rejectedId in @('B102', 'B103')) {
        if ($uiText -match [regex]::Escape($rejectedId)) {
            Write-Host "FAIL: rejected book $rejectedId appeared in output"
            $failures++
        } else {
            Write-Host "PASS: rejected book $rejectedId not listed"
        }
    }

    $positionB101 = $uiText.IndexOf('[1] B101')
    $positionB104 = $uiText.IndexOf('[2] B104')
    if ($positionB101 -ge 0 -and $positionB104 -gt $positionB101) {
        Write-Host "PASS: catalog insertion order is B101 then B104"
    } else {
        Write-Host "FAIL: catalog insertion order is wrong"
        $failures++
    }

    Write-Host "Compiling index sync test..."
    javac -encoding UTF-8 -cp out -d out tests/IndexSyncTest.java
    if ($LASTEXITCODE -ne 0) {
        throw "Test compilation failed."
    }

    Write-Host "Running index sync test..."
    java -cp out IndexSyncTest
    if ($LASTEXITCODE -ne 0) {
        $failures++
    }

    if ($failures -gt 0) {
        Write-Host "STEP ONE TESTS FAILED: $failures failure(s)."
        exit 1
    }

    Write-Host "STEP ONE TESTS PASSED."
} finally {
    Pop-Location
}
