package structures;

import model.Borrowing;

/**
 * القائمة المزدوجة — سجل الإعارة/الإرجاع الزمني.
 * المالك: Ibrahim (M2) — المهمة M2.1.
 *
 * TODO: أكمل add/removeByTransactionId/reset/next/previous/current/toArray/printAll.
 */
public class DoublyLinkedList {
    private static class Node {
        Borrowing data;
        Node prev;
        Node next;

        Node(Borrowing data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private Node cursor;
    private int size;

    public void add(Borrowing borrowing) {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.add");
    }

    public boolean removeByTransactionId(String transactionId) {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.removeByTransactionId");
    }

    public void reset() {
        cursor = head;
    }

    public boolean hasNext() {
        return cursor != null && cursor.next != null;
    }

    public Borrowing next() {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.next");
    }

    public boolean hasPrevious() {
        return cursor != null && cursor.prev != null;
    }

    public Borrowing previous() {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.previous");
    }

    public Borrowing current() {
        return cursor == null ? null : cursor.data;
    }

    public Object[] toArray() {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.toArray");
    }

    public void printAll() {
        throw new UnsupportedOperationException("TODO M2.1: DoublyLinkedList.printAll");
    }

    public int size() {
        return size;
    }
}
