package structures;

import model.Employee;
import model.ServiceRequest;

/**
 * القائمة الدائرية — دوران الموظفين.
 * المالك: Ibrahim (M2) — المهام M2.2 و M2.3.
 *
 * TODO: أكمل add/current/assignNext بحيث يعطي E1,E2,E1.
 */
public class CircularLinkedList {
    private static class Node {
        Employee data;
        Node next;

        Node(Employee data) {
            this.data = data;
        }
    }

    private Node cursor;
    private int size;

    public void add(Employee employee) {
        throw new UnsupportedOperationException("TODO M2.2: CircularLinkedList.add");
    }

    public Employee current() {
        return cursor == null ? null : cursor.data;
    }

    public Employee assignNext(ServiceRequest request) {
        throw new UnsupportedOperationException("TODO M2.3: CircularLinkedList.assignNext");
    }

    public int size() {
        return size;
    }
}
