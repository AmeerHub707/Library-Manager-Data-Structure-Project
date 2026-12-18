package structures;

import model.Book;

/**
 * القائمة الأحادية — الكتالوج الرئيسي للكتب.
 * المالك: Mohanned (M1) — المهمة M1.1.
 *
 * TODO: أكمل add/removeById/findById/findByIsbn/toArray/printAll/size.
 */
public class SinglyLinkedList {
    private static class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void add(Book book) {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.add");
    }

    public boolean removeById(String bookId) {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.removeById");
    }

    public Book findById(String bookId) {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.findById");
    }

    public Book findByIsbn(String isbn) {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.findByIsbn");
    }

    public Book[] toArray() {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.toArray");
    }

    public void printAll() {
        throw new UnsupportedOperationException("TODO M1.1: SinglyLinkedList.printAll");
    }

    public int size() {
        return size;
    }
}
