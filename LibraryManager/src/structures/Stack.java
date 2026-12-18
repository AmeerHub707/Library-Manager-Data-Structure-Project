package structures;

import model.OperationMemento;

/**
 * مكدس LIFO — Undo.
 * المالك: Mohanned (M1) — المهمة M1.3.
 *
 * TODO: أكمل push/pop/peek/isEmpty/size.
 */
public class Stack {
    private static class Node {
        OperationMemento data;
        Node next;

        Node(OperationMemento data) {
            this.data = data;
        }
    }

    private Node top;
    private int size;

    public void push(OperationMemento memento) {
        throw new UnsupportedOperationException("TODO M1.3: Stack.push");
    }

    public OperationMemento pop() {
        throw new UnsupportedOperationException("TODO M1.3: Stack.pop");
    }

    public OperationMemento peek() {
        throw new UnsupportedOperationException("TODO M1.3: Stack.peek");
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
