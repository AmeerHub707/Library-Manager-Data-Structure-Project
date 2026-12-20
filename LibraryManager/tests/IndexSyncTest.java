import core.Library;
import structures.BST;
import structures.HashTable;

import java.lang.reflect.Field;

/**
 * Verifies that Library.addBook keeps the catalog, BST, and HashTable indexes in sync.
 * The public search methods are not implemented yet, so this test inspects the private
 * index fields directly.
 */
public class IndexSyncTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) throws Exception {
        Library library = new Library();

        Field idField = Library.class.getDeclaredField("idIndex");
        idField.setAccessible(true);
        BST idIndex = (BST) idField.get(library);

        Field isbnField = Library.class.getDeclaredField("isbnIndex");
        isbnField.setAccessible(true);
        HashTable isbnIndex = (HashTable) isbnField.get(library);

        check("valid add returns true",
                library.addBook("B201", "978-9", "Indexed Book", "Author", 3));
        check("BST finds added book by ID", idIndex.search("B201") != null);
        check("HashTable finds added book by ISBN", isbnIndex.search("978-9") != null);
        check("BST size is 1", idIndex.size() == 1);
        check("HashTable size is 1", isbnIndex.size() == 1);

        check("duplicate ID rejected",
                !library.addBook("B201", "978-10", "Duplicate ID", "Author", 1));
        check("duplicate ISBN rejected",
                !library.addBook("B202", "978-9", "Duplicate ISBN", "Author", 1));
        check("indexes unchanged after rejected adds",
                idIndex.size() == 1 && isbnIndex.size() == 1);

        check("second valid add returns true",
                library.addBook("B200", "978-8", "Earlier ID", "Author", 1));
        check("BST finds both books",
                idIndex.search("B200") != null && idIndex.search("B201") != null);
        check("HashTable finds both ISBNs",
                isbnIndex.search("978-8") != null && isbnIndex.search("978-9") != null);
        check("index sizes are 2",
                idIndex.size() == 2 && isbnIndex.size() == 2);

        System.out.println("RESULT passed=" + passed + " failed=" + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }
}
