package structures;

import model.Book;

/**
 * شجرة البحث الثنائية — فهرس Book ID.
 * المالك: Mostafa (M3) — المهمة M3.1.
 *
 * TODO: أكمل insert/search/remove/inorder/toArray.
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

    public void insert(Book book) {
        throw new UnsupportedOperationException("TODO M3.1: BST.insert");
    }

    public Book search(String bookId) {
        throw new UnsupportedOperationException("TODO M3.1: BST.search");
    }

    public boolean remove(String bookId) {
        throw new UnsupportedOperationException("TODO M3.1: BST.remove");
    }

    public void inorder() {
        throw new UnsupportedOperationException("TODO M3.1: BST.inorder");
    }

    public Book[] toArray() {
        throw new UnsupportedOperationException("TODO M3.1: BST.toArray");
    }
}
