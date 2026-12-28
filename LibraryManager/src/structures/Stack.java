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
        if (memento == null) {
            return;
        }
        Node node = new Node(memento);
        node.next = top;
        top = node;
        size++;
    }

    public OperationMemento pop() {
        if (top == null) {
            return null;
        }
        OperationMemento result = top.data;
        top = top.next;
        size--;
        return result;
    }

    public OperationMemento peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
