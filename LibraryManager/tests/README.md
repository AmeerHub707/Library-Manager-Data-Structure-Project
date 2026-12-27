# Step Two Tests (`test2` branch)

Run from `LibraryManager`:

```powershell
powershell -ExecutionPolicy Bypass -File .\tests\run-step-two-tests.ps1
```

Or, if script execution is enabled:

```powershell
./tests/run-step-two-tests.ps1
```

The script compiles `src` and runs:

1. **Step Two UI test** — feeds options `1`, `2`, `3`, `4`, and `0` into the console app and checks:
   - adding books still works (Step One regression)
   - option `2` updates an existing book title and author
   - update rejects missing books, blank title, and blank author
   - failed updates do not change the catalog
   - option `3` deletes a middle book and removes it from the catalog
   - deleting a missing book fails cleanly
   - deleting head and final books works and empties the catalog
   - clean exit

2. **`LibraryStepTwoTest.java`** — verifies:
   - `Library.updateBook(...)` validation and trimming
   - update preserves copies and keeps index references/sizes stable
   - active-loan guard blocks deletion when `availableCopies < totalCopies`
   - deletion removes from catalog, BST, and HashTable
   - head/middle/tail deletion order and re-add after delete

3. **`IndexSyncStepTwoTest.java`** — existing index verification for:
   - BST/HashTable sync on add/update/remove
   - BST leaf/one-child/two-child removals
   - HashTable collision-chain removals
   - random add/update/remove sequence

4. **`QueueTest.java`** — verifies Mohanned's `Queue`:
   - FIFO enqueue/dequeue and peek
   - duplicate student ID prevention
   - null handling, contains, isEmpty, size

This branch is for Step Two testing only; do not merge it into `main` unless the team decides to keep the tests.
