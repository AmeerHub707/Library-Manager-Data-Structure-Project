# Step One Tests

Run from `LibraryManager`:

```powershell
./tests/run-step-one-tests.ps1
```

If PowerShell blocks scripts, use:

```powershell
powershell -ExecutionPolicy Bypass -File .\tests\run-step-one-tests.ps1
```

The script compiles `src` and runs:

1. **Step One UI test** — feeds option `1` and `4` inputs into the console app and checks:
   - empty catalog message
   - valid book added
   - duplicate book ID rejected
   - duplicate ISBN rejected
   - zero copies rejected
   - empty field rejected
   - invalid copies retry
   - catalog shows only valid books in insertion order
   - clean exit

2. **Index sync test** (`IndexSyncTest.java`) — verifies that `Library.addBook` updates:
   - the `SinglyLinkedList` catalog
   - the `BST` Book ID index
   - the `HashTable` ISBN index

`IndexSyncTest` expects `Library.addBook` to call `syncIndexes(book, "ADD")`.
