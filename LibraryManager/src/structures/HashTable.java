package structures;

import model.Book;

/**
 * جدول التجزئة — فهرس ISBN مع Chaining.
 * المالك: Mostafa (M3) — المهمة M3.2.
 *
 * TODO: أكمل hash/insert/search/remove/collisionCount.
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

    public void insert(Book book) {
        throw new UnsupportedOperationException("TODO M3.2: HashTable.insert");
    }

    public Book search(String isbn) {
        throw new UnsupportedOperationException("TODO M3.2: HashTable.search");
    }

    public boolean remove(String isbn) {
        throw new UnsupportedOperationException("TODO M3.2: HashTable.remove");
    }

    public int collisionCount() {
        return collisions;
    }

    public int size() {
        return size;
    }
}
