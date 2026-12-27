import core.Library;
import java.lang.reflect.Field;
import model.Book;
import structures.BST;
import structures.HashTable;
import structures.SinglyLinkedList;

public class LibraryStepTwoTest {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean ok) {
        if (ok) passed++;
        else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }

    private static Object field(Object target, String name) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(target);
    }

    private static BST ids(Library l) throws Exception {
        return (BST) field(l, "idIndex");
    }

    private static HashTable isbns(Library l) throws Exception {
        return (HashTable) field(l, "isbnIndex");
    }

    private static SinglyLinkedList catalog(Library l) throws Exception {
        return (SinglyLinkedList) field(l, "catalog");
    }

    private static boolean order(Library l, String... expected) throws Exception {
        Book[] actual = catalog(l).toArray();
        if (actual.length != expected.length) return false;
        for (int i = 0; i < expected.length; i++) {
            if (!expected[i].equals(actual[i].getBookId())) return false;
        }
        return true;
    }

    private static void validationAndUpdate() throws Exception {
        Library l = new Library();
        check("add B101", l.addBook("B101", "978-1", "Old Title", "Old Author", 2));
        check("add B102", l.addBook("B102", "978-2", "Other", "Author", 1));
        Book original = catalog(l).findById("B101");

        check("null/blank/missing update arguments rejected",
                !l.updateBook(null, "T", "A")
                && !l.updateBook("   ", "T", "A")
                && !l.updateBook("B101", null, "A")
                && !l.updateBook("B101", "   ", "A")
                && !l.updateBook("B101", "T", null)
                && !l.updateBook("B101", "T", "   ")
                && !l.updateBook("B999", "T", "A"));

        check("failed updates leave book and indexes unchanged",
                "Old Title".equals(original.getTitle())
                && "Old Author".equals(original.getAuthor())
                && ids(l).size() == 2
                && isbns(l).size() == 2
                && ids(l).search("B101") == original
                && isbns(l).search("978-1") == original);

        check("trimmed update succeeds",
                l.updateBook("  B101  ", "  New Title  ", "  New Author  "));
        check("updated fields are trimmed",
                "New Title".equals(original.getTitle())
                && "New Author".equals(original.getAuthor()));
        check("update preserves copy counts",
                original.getTotalCopies() == 2 && original.getAvailableCopies() == 2);
        check("update keeps index references and sizes",
                ids(l).size() == 2
                && isbns(l).size() == 2
                && ids(l).search("B101") == original
                && isbns(l).search("978-1") == original);
    }

    private static void deletionAndGuard() throws Exception {
        Library l = new Library();
        check("add B201", l.addBook("B201", "978-201", "Book 201", "Author", 1));
        check("add B202", l.addBook("B202", "978-202", "Book 202", "Author", 1));
        check("add B203", l.addBook("B203", "978-203", "Book 203", "Author", 1));

        Book b202 = catalog(l).findById("B202");
        b202.setAvailableCopies(0);
        check("active loan guard blocks deletion",
                !l.removeBook("B202")
                && catalog(l).findById("B202") == b202
                && ids(l).size() == 3
                && isbns(l).size() == 3);
        b202.setAvailableCopies(1);

        check("delete middle book with trimmed ID", l.removeBook("  B202  "));
        check("catalog order after middle delete", order(l, "B201", "B203"));
        check("indexes consistent after middle delete",
                ids(l).search("B202") == null
                && isbns(l).search("978-202") == null
                && ids(l).size() == 2
                && isbns(l).size() == 2
                && ids(l).search("B201") != null
                && isbns(l).search("978-203") != null);

        check("delete head book", l.removeBook("B201") && order(l, "B203"));
        check("delete final book", l.removeBook("B203") && order(l)
                && ids(l).size() == 0 && isbns(l).size() == 0);
        check("invalid deletes rejected on empty catalog",
                !l.removeBook("B999") && !l.removeBook(null) && !l.removeBook("   ")
                && ids(l).size() == 0 && isbns(l).size() == 0);
        check("re-add deleted B202 works cleanly",
                l.addBook("B202", "978-202", "Algorithms", "CLRS", 1)
                && ids(l).size() == 1
                && isbns(l).size() == 1
                && ids(l).search("B202") != null
                && isbns(l).search("978-202") != null);
        check("update on deleted B201 fails",
                !l.updateBook("B201", "X", "Y") && ids(l).size() == 1);
    }

    public static void main(String[] args) throws Exception {
        validationAndUpdate();
        deletionAndGuard();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
