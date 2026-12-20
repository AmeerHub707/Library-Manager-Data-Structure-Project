package structures;

import model.Book;

/**
 * شجرة البحث الثنائية — فهرس Book ID.
 * المالك: Mostafa (M3) — المهمة M3.1.
 *
 * القاعدة: لكل عقدة، كل ما في يسارها أصغر (حسب bookId)، وكل ما في يمينها أكبر.
 * المقارنة بـ String.compareTo (مقارنة حرفية).
 * الشجرة تخزن مرجع الكتاب نفسه (نفس الكائن الموجود في الكتالوج)، لا نسخة.
 */
public class BST {
    private static class Node {
        Book data;
        Node left;
        Node right;

        Node(Book data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;

    /** يستعمل داخل remove لمعرفة هل حُذف شيء فعلًا. */
    private boolean removed;

    /** يستعمل داخل toArray لمعرفة الخانة التالية في المصفوفة. */
    private int fillIndex;

    // ===================== الإضافة =====================

    /**
     * يضيف الكتاب في مكانه الصحيح. الـ ID المكرر يُتجاهل
     * (التحقق من التكرار مسؤولية Library، وهذا مجرد حماية إضافية).
     * التعقيد: O(h) حيث h ارتفاع الشجرة — O(log n) متوازنة، O(n) أسوأ حالة.
     */
    public void insert(Book book) {
        if (book == null || book.getBookId() == null) {
            return;
        }
        Node newNode = new Node(book);
        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        String key = book.getBookId();
        Node current = root;
        while (true) {
            int cmp = key.compareTo(current.data.getBookId());
            if (cmp == 0) {
                return; // موجود مسبقًا
            } else if (cmp < 0) {
                if (current.left == null) {
                    current.left = newNode;
                    size++;
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = newNode;
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    // ===================== البحث =====================

    /** يرجع الكتاب إن وُجد، أو null. التعقيد: O(h). */
    public Book search(String bookId) {
        if (bookId == null) {
            return null;
        }
        Node current = root;
        while (current != null) {
            int cmp = bookId.compareTo(current.data.getBookId());
            if (cmp == 0) {
                return current.data;
            }
            current = (cmp < 0) ? current.left : current.right;
        }
        return null;
    }

    // ===================== الحذف =====================

    /**
     * يحذف الكتاب صاحب الـ ID. يرجع true إن وُجد وحُذف.
     * الحالات الثلاث:
     *   1) ورقة: تُحذف مباشرة.
     *   2) ولد واحد: الأب يأشّر على الولد مباشرة.
     *   3) ولدان: ننسخ أصغر عقدة في الفرع الأيمن (Inorder Successor) مكانها،
     *      ثم نحذف تلك العقدة من الفرع الأيمن.
     */
    public boolean remove(String bookId) {
        if (bookId == null) {
            return false;
        }
        removed = false;
        root = removeRec(root, bookId);
        if (removed) {
            size--;
        }
        return removed;
    }

    /** يرجع جذر الشجرة الفرعية بعد الحذف. */
    private Node removeRec(Node node, String bookId) {
        if (node == null) {
            return null; // غير موجود
        }
        int cmp = bookId.compareTo(node.data.getBookId());
        if (cmp < 0) {
            node.left = removeRec(node.left, bookId);
            return node;
        }
        if (cmp > 0) {
            node.right = removeRec(node.right, bookId);
            return node;
        }

        // وجدنا العقدة
        removed = true;

        // الحالة 1 و 2: صفر أو ولد واحد
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }

        // الحالة 3: ولدان
        Node successor = minNode(node.right);
        node.data = successor.data;
        node.right = removeMin(node.right);
        return node;
    }

    /** أصغر عقدة: يسار يسار حتى النهاية. */
    private Node minNode(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /** يحذف أصغر عقدة من الشجرة الفرعية ويرجع جذرها الجديد. */
    private Node removeMin(Node node) {
        if (node.left == null) {
            return node.right;
        }
        node.left = removeMin(node.left);
        return node;
    }

    // ===================== الطباعة والتحويل =====================

    /** طباعة مرتبة حسب ID: يسار ← العقدة ← يمين. */
    public void inorder() {
        if (root == null) {
            System.out.println("BST is empty.");
            return;
        }
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node == null) {
            return;
        }
        inorderRec(node.left);
        System.out.println(node.data);
        inorderRec(node.right);
    }

    /** مصفوفة مرتبة تصاعديًا حسب ID — جاهزة للـ Binary Search. */
    public Book[] toArray() {
        Book[] result = new Book[size];
        fillIndex = 0;
        fillRec(root, result);
        return result;
    }

    private void fillRec(Node node, Book[] result) {
        if (node == null) {
            return;
        }
        fillRec(node.left, result);
        result[fillIndex++] = node.data;
        fillRec(node.right, result);
    }

    // ===================== مساعدات =====================

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** ارتفاع الشجرة (عدد المستويات) — مفيد لتوضيح أفضل/أسوأ حالة في التقرير. */
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }
}
