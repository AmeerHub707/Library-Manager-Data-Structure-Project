package structures;

import model.Book;

/**
 * جدول التجزئة — فهرس ISBN مع Chaining.
 * المالك: Mostafa (M3) — المهمة M3.2.
 */
public class HashTable {
    private static class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
        }
    }

    private final Node[] buckets;
    private int size;
    private int collisions;

    public HashTable(int capacity) {
        this.buckets = new Node[capacity];
    }

    // Polynomial hash: h = h * 31 + c (mod capacity)
    private int hash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (h * 31 + key.charAt(i)) % buckets.length;
        }
        return h;
    }

    public void insert(Book book) {
        if (book == null || book.getIsbn() == null || search(book.getIsbn()) != null) {
            return;
        }
        int index = hash(book.getIsbn());
        if (buckets[index] != null) {
            collisions++; // الخانة مشغولة: تصادم
        }
        Node node = new Node(book);
        node.next = buckets[index];
        buckets[index] = node;
        size++;
    }

    public Book search(String isbn) {
        if (isbn == null) {
            return null;
        }
        Node current = buckets[hash(isbn)];
        while (current != null) {
            if (current.data.getIsbn().equals(isbn)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String isbn) {
        if (isbn == null) {
            return false;
        }
        int index = hash(isbn);
        Node current = buckets[index];
        Node previous = null;
        while (current != null) {
            if (current.data.getIsbn().equals(isbn)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    // عدد التصادمات التراكمي وقت الإضافة (لا ينقص مع الحذف)
    public int collisionCount() {
        return collisions;
    }

    public int size() {
        return size;
    }
}
