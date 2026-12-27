package structures;

import model.Borrowing;

/**
 * Doubly Linked List - Ibrahim (M2.1)
 * Borrowing History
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

    // Add borrowing to the end of the list
    public void add(Borrowing borrowing) {

        if (borrowing == null) return;

        Node node = new Node(borrowing);

        if (head == null) {

            head = tail = node;

            if (cursor == null) {
                cursor = node;
            }

        } else {

            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        size++;
    }

    // Remove borrowing by transaction ID
    public boolean removeByTransactionId(String transactionId) {

        if (transactionId == null) return false;

        Node node = head;

        while (node != null &&
               !transactionId.equals(node.data.getTransactionId())) {

            node = node.next;
        }

        if (node == null) return false;

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }

        if (cursor == node) {
            cursor = (node.next != null) ? node.next : node.prev;
        }

        node.prev = null;
        node.next = null;

        size--;

        return true;
    }

    // Reset cursor to the first node
    public void reset() {
        cursor = head;
    }

    public boolean hasNext() {
        return cursor != null && cursor.next != null;
    }

    // Move forward
    public Borrowing next() {

        if (cursor == null || cursor.next == null) {
            return null;
        }

        cursor = cursor.next;

        return cursor.data;
    }

    public boolean hasPrevious() {
        return cursor != null && cursor.prev != null;
    }

    // Move backward
    public Borrowing previous() {

        if (cursor == null || cursor.prev == null) {
            return null;
        }

        cursor = cursor.prev;

        return cursor.data;
    }

    // Return current borrowing
    public Borrowing current() {
        return cursor == null ? null : cursor.data;
    }

    // Convert list to array
    public Object[] toArray() {

        Object[] result = new Object[size];

        Node node = head;
        int i = 0;

        while (node != null) {
            result[i++] = node.data;
            node = node.next;
        }

        return result;
    }

    // Print borrowing history
    public void printAll() {

        if (head == null) {
            System.out.println("No history yet.");
            return;
        }

        Node node = head;

        while (node != null) {
            System.out.println(node.data);
            node = node.next;
        }
    }

    public int size() {
        return size;
    }
}