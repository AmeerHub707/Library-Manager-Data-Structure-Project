package structures;

import model.Book;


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
        if (book == null) {
            return;
        }
        Node newNode = new Node(book);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }


    public boolean removeById(String bookId) {
        if (head == null) {
            return false;
        }
        if (head.data.getBookId().equals(bookId)) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }
        Node previous = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.getBookId().equals(bookId)) {
                previous.next = current.next;
                if (current == tail) {
                    tail = previous;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }


    public Book findById(String bookId) {
        Node current = head;
        while (current != null) {
            if (current.data.getBookId().equals(bookId)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }


    public Book findByIsbn(String isbn) {
        Node current = head;
        while (current != null) {
            if (current.data.getIsbn().equals(isbn)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }


    public Book[] toArray() {
        Book[] result = new Book[size];
        Node current = head;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }


    public void printAll() {
        if (head == null) {
            System.out.println("No books in catalog.");
            return;
        }
        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println("[" + index + "] " + current.data);
            index++;
            current = current.next;
        }
    }

    public int size() {
        return size;
    }
}
