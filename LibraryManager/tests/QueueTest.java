import model.Student;
import structures.Queue;

public class QueueTest {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean ok) {
        if (ok) passed++;
        else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        check("new queue is empty",
                q.isEmpty() && q.size() == 0 && q.peek() == null
                && q.dequeue() == null && !q.contains("S1"));

        q.enqueue(null);
        check("enqueue null is ignored", q.isEmpty() && q.size() == 0);

        Student a = new Student("S1", "Ali");
        Student b = new Student("S2", "Bilal");
        Student c = new Student("S3", "Cara");
        q.enqueue(a);
        q.enqueue(b);
        q.enqueue(c);
        check("enqueue three students",
                !q.isEmpty() && q.size() == 3 && q.peek() == a);
        check("contains checks IDs and null",
                q.contains("S1") && q.contains("S2") && q.contains("S3")
                && !q.contains("S4") && !q.contains(null));

        q.enqueue(new Student("S2", "Duplicate Bilal"));
        check("duplicate student ID is ignored",
                q.size() == 3 && q.peek() == a);
        check("dequeue removes FIFO front",
                q.dequeue() == a && q.size() == 2
                && q.peek() == b && !q.contains("S1"));

        Student d = new Student("S4", "Dina");
        q.enqueue(d);
        check("interleaved enqueue/dequeue keeps FIFO",
                q.dequeue() == b && q.dequeue() == c
                && q.size() == 1 && q.peek() == d);
        check("dequeue last student empties queue",
                q.dequeue() == d && q.isEmpty() && q.size() == 0
                && q.peek() == null && q.dequeue() == null);

        q.enqueue(a);
        check("queue works again after becoming empty",
                q.size() == 1 && q.dequeue() == a && q.isEmpty());

        System.out.println(passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
