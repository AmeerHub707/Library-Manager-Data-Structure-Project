package structures;

import model.Student;

/**
 * طابور FIFO — قائمة انتظار طالب لكل كتاب.
 * المالك: Mohanned (M1) — المهمة M1.2.
 *
 * TODO: أكمل enqueue/dequeue/peek/contains/isEmpty/size.
 */
public class Queue {
    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public void enqueue(Student student) {
        throw new UnsupportedOperationException("TODO M1.2: Queue.enqueue");
    }

    public Student dequeue() {
        throw new UnsupportedOperationException("TODO M1.2: Queue.dequeue");
    }

    public Student peek() {
        throw new UnsupportedOperationException("TODO M1.2: Queue.peek");
    }

    public boolean contains(String studentId) {
        throw new UnsupportedOperationException("TODO M1.2: Queue.contains");
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
