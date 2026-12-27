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

    Write-Host "Compiling Step Two tests..."
    $testSources = @(
        'tests/LibraryStepTwoTest.java',
        'tests/IndexSyncStepTwoTest.java',
        'tests/QueueTest.java'
    )
    javac -encoding UTF-8 -cp out -d out $testSources
    if ($LASTEXITCODE -ne 0) {
        throw "Test compilation failed."
    }

    Write-Host "Running Step Two UI test..."
    $inputText = @'
4
1
B101
978-1
Data Structures
Mark Allen
2
1
B102
978-2
Algorithms
CLRS
1
1
B103
978-3
Operating Systems
Silberschatz
3
2
  B101
  Data Structures 2nd
  Mark Allen
4
2
B999
Ghost
Nobody
2
B101

Mark Allen
2
B101
Title X

4
3
B102
4
3
B999
3
B101
3
B103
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
        @{ Name = 'Successful adds'; Pattern = 'Book added successfully\.'; Expected = 3 },
        @{ Name = 'Successful update'; Pattern = 'Book updated successfully\.'; Expected = 1 },
        @{ Name = 'Rejected updates'; Pattern = 'Failed: book not found or invalid title/author\.'; Expected = 3 },
        @{ Name = 'Successful deletes'; Pattern = 'Book deleted successfully\.'; Expected = 3 },
        @{ Name = 'Rejected delete'; Pattern = 'Failed: book not found or cannot be deleted\.'; Expected = 1 },
        @{ Name = 'Empty catalog shown before adds and after deletes'; Pattern = 'No books in catalog\.'; Expected = 2 },
        @{ Name = 'Updated B101 catalog row shown three times'; Pattern = '\[1\] B101 \| 978-1 \| Data Structures 2nd \| Mark Allen \| copies=2/2'; Expected = 3 },
        @{ Name = 'B102 row appears only before deletion'; Pattern = '\[2\] B102 \| 978-2 \| Algorithms \| CLRS \| copies=1/1'; Expected = 2 },
        @{ Name = 'B103 moves to position 2 after B102 delete'; Pattern = '\[2\] B103 \| 978-3 \| Operating Systems \| Silberschatz \| copies=3/3'; Expected = 1 },
        @{ Name = 'Clean exit'; Pattern = 'Goodbye\.'; Expected = 1 }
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

    foreach ($rejectedText in @('Ghost', 'Title X')) {
        if ($uiText -match [regex]::Escape($rejectedText)) {
            Write-Host "FAIL: rejected update text '$rejectedText' appeared in output"
            $failures++
        } else {
            Write-Host "PASS: rejected update text '$rejectedText' not listed"
        }
    }

    foreach ($testClass in @('LibraryStepTwoTest', 'IndexSyncStepTwoTest', 'QueueTest')) {
        Write-Host "Running $testClass..."
        java "-Dfile.encoding=UTF-8" -cp out $testClass
        if ($LASTEXITCODE -ne 0) {
            $failures++
        }
    }

    if ($failures -gt 0) {
        Write-Host "STEP TWO TESTS FAILED: $failures failure(s)."
        exit 1
    }

    Write-Host "STEP TWO TESTS PASSED."
} finally {
    Pop-Location
}
