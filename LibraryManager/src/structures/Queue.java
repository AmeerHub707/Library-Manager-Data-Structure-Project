package structures;

import model.Student;

/**
 * طابور FIFO — قائمة انتظار طالب لكل كتاب.
 * المالك: Mohanned (M1) — المهمة M1.2.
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
        if (student == null) {
            return;
        }
        if (contains(student.getStudentId())) {
            return;
        }
        Node newNode = new Node(student);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public Student dequeue() {
        if (front == null) {
            return null;
        }
        Student result = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return result;
    }

    public Student peek() {
        if (front == null) {
            return null;
        }
        return front.data;
    }

    public boolean contains(String studentId) {
        if (studentId == null) {
            return false;
        }
        Node current = front;
        while (current != null) {
            if (studentId.equals(current.data.getStudentId())) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
