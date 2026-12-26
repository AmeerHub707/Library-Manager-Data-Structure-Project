import core.Library;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import model.Book;
import structures.BST;
import structures.HashTable;

public class IndexSyncStepTwoTest {
    static int passed, failed;

    static void check(String name, boolean ok) {
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }

    static Object field(Object o, String name) throws Exception {
        Field f = o.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(o);
    }

    static BST ids(Library l) throws Exception { return (BST) field(l, "idIndex"); }
    static HashTable isbns(Library l) throws Exception { return (HashTable) field(l, "isbnIndex"); }

    static boolean sizes(Library l, int n) throws Exception {
        return ids(l).size() == n && isbns(l).size() == n;
    }

    static boolean found(Library l, String id, String isbn) throws Exception {
        Book b = ids(l).search(id);
        return b != null && b == isbns(l).search(isbn);
    }

    static boolean gone(Library l, String id, String isbn) throws Exception {
        return ids(l).search(id) == null && isbns(l).search(isbn) == null;
    }

    static Book book(String id, String isbn) { return new Book(id, isbn, "T", "A", 1); }

    static void sequence() throws Exception {
        Library l = new Library();
        l.addBook("B101", "978-1", "Data Structures", "Mark Allen", 2);
        check("T1 add B101", found(l, "B101", "978-1") && sizes(l, 1));
        Book original = ids(l).search("B101");

        l.addBook("B102", "978-2", "Algorithms", "Cormen", 1);
        l.addBook("B103", "978-3", "Java", "Bloch", 1);
        check("T2 add B102, B103", sizes(l, 3));

        boolean ok = l.updateBook("B101", "Data Structures 2nd", "Mark A.");
        check("T3 update keeps same reference and sizes", ok && sizes(l, 3)
                && ids(l).search("B101") == original && isbns(l).search("978-1") == original);
        check("T3 new title and author visible", original.getTitle().equals("Data Structures 2nd")
                && original.getAuthor().equals("Mark A."));
        check("T3 update missing B999", !l.updateBook("B999", "X", "Y") && sizes(l, 3)
                && found(l, "B101", "978-1") && found(l, "B102", "978-2") && found(l, "B103", "978-3"));

        check("T4 remove B102", l.removeBook("B102") && gone(l, "B102", "978-2") && sizes(l, 2)
                && found(l, "B101", "978-1") && found(l, "B103", "978-3"));
        check("T5 remove missing B999", !l.removeBook("B999") && sizes(l, 2));
        check("T6 re-add B102", l.addBook("B102", "978-2", "Algorithms", "Cormen", 1)
                && sizes(l, 3) && found(l, "B102", "978-2"));
        l.removeBook("B101"); l.removeBook("B102"); l.removeBook("B103");
        check("T7 remove all", sizes(l, 0) && gone(l, "B101", "978-1")
                && gone(l, "B102", "978-2") && gone(l, "B103", "978-3"));

        l.addBook("B101", "978-1", "Again", "Someone", 1);
        check("E  re-add after remove", sizes(l, 1) && found(l, "B101", "978-1")
                && ids(l).search("B101") != original);
    }

    static void bstCase(String name, String[] add, String... remove) {
        BST t = new BST();
        for (String id : add) t.insert(book(id, id));
        boolean ok = true;
        int size = add.length;
        for (String r : remove) {
            ok &= t.remove(r) && t.search(r) == null && t.size() == --size && !t.remove(r) && t.size() == size;
            Book[] a = t.toArray();
            ok &= a.length == size;
            for (int i = 0; i < a.length; i++) {
                ok &= t.search(a[i].getBookId()) == a[i];
                if (i > 0) ok &= a[i - 1].getBookId().compareTo(a[i].getBookId()) < 0;
            }
            PrintStream old = System.out;
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            System.setOut(new PrintStream(out));
            t.inorder();
            System.setOut(old);
            StringBuilder expected = new StringBuilder();
            for (Book b : a) expected.append(b).append(System.lineSeparator());
            if (size > 0) ok &= out.toString().equals(expected.toString());
        }
        check(name, ok);
    }

    static void bst() {
        bstCase("C  leaf", new String[]{"B102", "B101", "B103"}, "B101", "B103");
        bstCase("C  left child only", new String[]{"B105", "B103", "B101"}, "B103");
        bstCase("C  right child only", new String[]{"B102", "B103", "B104"}, "B103");
        bstCase("C  root with one child", new String[]{"B102", "B103"}, "B102");
        bstCase("C  two children, direct successor", new String[]{"B102", "B101", "B103", "B104"}, "B102");
        bstCase("C  two children, deep successor",
                new String[]{"B102", "B101", "B106", "B104", "B107", "B105"}, "B102");
        bstCase("C  suggested shape", new String[]{"B102", "B101", "B103", "B100", "B104", "B105"},
                "B101", "B103", "B102", "B100", "B105", "B104");
    }

    static String[] colliding(HashTable t, int n) throws Exception {
        Method h = HashTable.class.getDeclaredMethod("hash", String.class);
        h.setAccessible(true);
        String[] r = new String[n];
        int count = 0, target = (Integer) h.invoke(t, "978-1");
        for (int i = 1; count < n; i++) {
            if ((Integer) h.invoke(t, "978-" + i) == target) r[count++] = "978-" + i;
        }
        return r;
    }

    static void hash() throws Exception {
        String[] k = colliding(new HashTable(101), 3);
        System.out.println("      colliding ISBNs: " + String.join(", ", k));
        String[] names = {"tail", "middle", "head"};
        for (int r = 0; r < 3; r++) {
            HashTable t = new HashTable(101);
            for (String s : k) t.insert(book(s, s));
            boolean ok = t.size() == 3 && t.collisionCount() == 2 && t.remove(k[r])
                    && t.size() == 2 && t.collisionCount() == 2 && !t.remove(k[r]) && t.size() == 2;
            for (int i = 0; i < 3; i++) ok &= (t.search(k[i]) != null) == (i != r);
            check("D  remove " + names[r] + " of chain", ok);
        }
        HashTable t = new HashTable(101);
        t.insert(book("B1", k[0]));
        check("D  missing ISBN in used bucket", !t.remove(k[1]) && t.size() == 1);
        check("D  single node bucket", t.remove(k[0]) && t.size() == 0 && t.search(k[0]) == null);
    }

    static void random() throws Exception {
        Library l = new Library();
        boolean[] in = new boolean[400];
        int n = 0;
        Random rnd = new Random(7);
        boolean ok = true;
        for (int step = 0; step < 20000; step++) {
            int i = rnd.nextInt(400);
            String id = "B" + i, isbn = "978-" + i;
            int op = rnd.nextInt(3);
            if (op == 0) { ok &= l.addBook(id, isbn, "T", "A", 1) == !in[i]; if (!in[i]) n++; in[i] = true; }
            else if (op == 1) ok &= l.updateBook(id, "T" + step, "A") == in[i];
            else { ok &= l.removeBook(id) == in[i]; if (in[i]) n--; in[i] = false; }
            ok &= sizes(l, n);
            if (step % 100 == 0)
                for (int j = 0; j < 400; j++)
                    ok &= in[j] ? found(l, "B" + j, "978-" + j) : gone(l, "B" + j, "978-" + j);
        }
        check("R  20000 random add/update/remove", ok);
    }

    static void collisionsOnUpdate() throws Exception {
        Library l = new Library();
        String[] k = colliding(isbns(l), 2);
        l.addBook("B1", k[0], "T", "A", 1);
        l.addBook("B2", k[1], "T", "A", 1);
        int before = isbns(l).collisionCount();
        for (int i = 0; i < 5; i++) l.updateBook("B1", "T" + i, "A");
        System.out.println("INFO  collisionCount before 5 updates = " + before
                + ", after = " + isbns(l).collisionCount());
    }

    public static void main(String[] args) throws Exception {
        sequence(); bst(); hash(); random(); collisionsOnUpdate();
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
