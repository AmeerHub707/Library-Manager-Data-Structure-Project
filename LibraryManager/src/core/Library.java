package core;

import java.time.LocalDate;

import algorithms.PerformanceTracker;
import model.Book;
import model.Borrowing;
import model.Employee;
import model.OperationMemento;
import model.ServiceRequest;
import model.Student;
import structures.BST;
import structures.CircularLinkedList;
import structures.DoublyLinkedList;
import structures.HashTable;
import structures.Queue;
import structures.SinglyLinkedList;
import structures.Stack;

/**
 * منسّق النظام — الملف المشترك.
 * الهيكل والتوقيعات: Amir (L2، L4).
 * borrow/return/recordEffect: Mohanned (M1.4–M1.6).
 * syncIndexes/search/compare: Mostafa (M3.3–M3.6).
 * history/assignNextService: Ibrahim (M2.3، M2.6).
 * undo: Amir (L3).
 */
public class Library {

    private final SinglyLinkedList catalog = new SinglyLinkedList();
    private final BST idIndex = new BST();
    private final HashTable isbnIndex = new HashTable(101);
    private final DoublyLinkedList history = new DoublyLinkedList();
    private final CircularLinkedList employees = new CircularLinkedList();
    private final Stack undoStack = new Stack();
    private final PerformanceTracker tracker = new PerformanceTracker();

    /* سجل الطلاب — قائمة أحادية بسيطة داخل Library (ممنوع ArrayList). */
    private static class StudentNode {
        Student data;
        StudentNode next;

        StudentNode(Student data) {
            this.data = data;
        }
    }

    private StudentNode studentHead;
    private int studentCount;

    // ===================== الكتالوج =====================

    public boolean addBook(String bookId, String isbn, String title, String author, int totalCopies) {
        if (bookId == null || bookId.isBlank()
                || isbn == null || isbn.isBlank()
                || title == null || title.isBlank()
                || author == null || author.isBlank()
                || totalCopies <= 0) {
            return false;
        }

        String cleanBookId = bookId.trim();
        String cleanIsbn = isbn.trim();
        String cleanTitle = title.trim();
        String cleanAuthor = author.trim();

        if (catalog.findById(cleanBookId) != null
                || catalog.findByIsbn(cleanIsbn) != null) {
            return false;
        }

        Book book = new Book(cleanBookId, cleanIsbn, cleanTitle, cleanAuthor, totalCopies);
        catalog.add(book);
        syncIndexes(book, "ADD");
        return true;
    }

    public boolean updateBook(String bookId, String title, String author) {
        if (bookId == null || bookId.isBlank()
                || title == null || title.isBlank()
                || author == null || author.isBlank()) {
            return false;
        }

        String cleanBookId = bookId.trim();
        String cleanTitle = title.trim();
        String cleanAuthor = author.trim();

        Book book = catalog.findById(cleanBookId);
        if (book == null) {
            return false;
        }

        book.setTitle(cleanTitle);
        book.setAuthor(cleanAuthor);
        syncIndexes(book, "UPDATE");
        return true;
    }

    public boolean removeBook(String bookId) {
        if (bookId == null || bookId.isBlank()) {
            return false;
        }

        String cleanBookId = bookId.trim();
        Book book = catalog.findById(cleanBookId);
        if (book == null) {
            return false;
        }

        if (book.getAvailableCopies() < book.getTotalCopies()) {
            return false;
        }

        if (!catalog.removeById(cleanBookId)) {
            return false;
        }

        syncIndexes(book, "REMOVE");
        return true;
    }

    public void printCatalog() {
        catalog.printAll();
    }

    // ===================== الطلاب =====================

    public boolean registerStudent(String studentId, String name) {
        if (studentId == null || studentId.isBlank() || name == null || name.isBlank()) {
            return false;
        }
        if (findStudent(studentId) != null) {
            return false;
        }
        StudentNode node = new StudentNode(new Student(studentId, name));
        node.next = studentHead;
        studentHead = node;
        studentCount++;
        return true;
    }

    public Student findStudent(String studentId) {
        StudentNode current = studentHead;
        while (current != null) {
            if (current.data.getStudentId().equals(studentId)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public int getStudentCount() {
        return studentCount;
    }

    // ===================== الموظفون =====================

    public void addEmployee(String employeeId, String name) {
        employees.add(new Employee(employeeId, name));
    }

    // ===================== الإعارة والإرجاع =====================

    public boolean borrow(String studentId, String bookId) {
        if (studentId == null || studentId.isBlank()
                || bookId == null || bookId.isBlank()) {
            return false;
        }

        String cleanStudentId = studentId.trim();
        String cleanBookId = bookId.trim();

        Student student = findStudent(cleanStudentId);
        Book book = catalog.findById(cleanBookId);
        if (student == null || book == null) {
            return false;
        }

        if (findActiveBorrowing(cleanStudentId, cleanBookId) != null) {
            return false;
        }

        if (book.getAvailableCopies() > 0) {
            int availableBefore = book.getAvailableCopies();
            book.setAvailableCopies(availableBefore - 1);

            Borrowing borrowing = new Borrowing(
                    nextTransactionId(),
                    cleanStudentId,
                    cleanBookId,
                    LocalDate.now().toString()
            );
            history.add(borrowing);

            OperationMemento memento = new OperationMemento(
                    OperationMemento.BORROW, borrowing, book, availableBefore
            );
            recordEffect(memento);
            return true;
        }

        Queue queue = getOrCreateQueue(cleanBookId);
        if (queue.contains(cleanStudentId)) {
            return false;
        }
        queue.enqueue(student);
        return true;
    }

    public boolean returnBook(String studentId, String bookId) {
        if (studentId == null || studentId.isBlank()
                || bookId == null || bookId.isBlank()) {
            return false;
        }

        String cleanStudentId = studentId.trim();
        String cleanBookId = bookId.trim();

        Student student = findStudent(cleanStudentId);
        Book book = catalog.findById(cleanBookId);
        if (student == null || book == null) {
            return false;
        }

        Borrowing active = findActiveBorrowing(cleanStudentId, cleanBookId);
        if (active == null) {
            return false;
        }

        int availableBefore = book.getAvailableCopies();
        active.markReturned();
        book.setAvailableCopies(availableBefore + 1);

        Queue queue = findQueue(cleanBookId);
        Student nextStudent = null;
        if (queue != null && !queue.isEmpty()) {
            nextStudent = queue.dequeue();
        }

        OperationMemento memento = new OperationMemento(
                OperationMemento.RETURN_WITH_HANDOFF, active, book, availableBefore
        );

        if (nextStudent != null) {
            book.setAvailableCopies(book.getAvailableCopies() - 1);

            Borrowing nextBorrowing = new Borrowing(
                    nextTransactionId(),
                    nextStudent.getStudentId(),
                    cleanBookId,
                    LocalDate.now().toString()
            );
            history.add(nextBorrowing);
            memento.setHandoff(nextBorrowing, nextStudent, true);
        } else {
            memento.setHandoff(null, null, false);
        }

        recordEffect(memento);
        return true;
    }

    void recordEffect(OperationMemento memento) {
        if (memento == null) {
            return;
        }
        undoStack.push(memento);
    }

    // ===================== Undo =====================

    public boolean undo() {
        throw new UnsupportedOperationException("TODO L3: Library.undo");
    }

    // ===================== السجل والخدمة =====================

    public void printHistory() {
        throw new UnsupportedOperationException("TODO M2.1: Library.printHistory");
    }

    public void resetHistory() {
        throw new UnsupportedOperationException("TODO M2.1: Library.resetHistory");
    }

    public String historyNext() {
        throw new UnsupportedOperationException("TODO M2.6: Library.historyNext");
    }

    public String historyPrevious() {
        throw new UnsupportedOperationException("TODO M2.6: Library.historyPrevious");
    }

    public boolean assignNextService(String requestId, String description) {
        throw new UnsupportedOperationException("TODO M2.3: Library.assignNextService");
    }

    // ===================== البحث والمقارنة =====================

    public Book searchById(String bookId, String method) {
        throw new UnsupportedOperationException("TODO M3.4: Library.searchById");
    }

    public Book searchByIsbn(String isbn) {
        throw new UnsupportedOperationException("TODO M3.2: Library.searchByIsbn");
    }

    public String comparePerformance() {
        throw new UnsupportedOperationException("TODO M3.5/M3.6: Library.comparePerformance");
    }

    /** تزامن الفهارس: ADD / UPDATE / REMOVE — يملكها M3. */
    public void syncIndexes(Book book, String operation) {
        if (book == null || operation == null) {
            return;
        }
        switch (operation) {
            case "ADD":
                idIndex.insert(book);
                isbnIndex.insert(book);
                break;
            case "UPDATE":
                // ID و ISBN لا يتغيران؛ نعيد الإدراج ليشير الفهرس إلى نفس الكائن المعدّل
                idIndex.remove(book.getBookId());
                isbnIndex.remove(book.getIsbn());
                idIndex.insert(book);
                isbnIndex.insert(book);
                break;
            case "REMOVE":
                idIndex.remove(book.getBookId());
                isbnIndex.remove(book.getIsbn());
                break;
            default:
                throw new IllegalArgumentException("Unknown index operation: " + operation);
        }
    }

    // ===================== مساعدات للـ Undo =====================

    public Borrowing findActiveBorrowing(String studentId, String bookId) {
        if (studentId == null || bookId == null) {
            return null;
        }
        String cleanStudentId = studentId.trim();
        String cleanBookId = bookId.trim();

        Object[] entries = history.toArray();
        for (int i = 0; i < entries.length; i++) {
            if (!(entries[i] instanceof Borrowing)) {
                continue;
            }
            Borrowing borrowing = (Borrowing) entries[i];
            if (borrowing.isActive()
                    && cleanStudentId.equals(borrowing.getStudentId())
                    && cleanBookId.equals(borrowing.getBookId())) {
                return borrowing;
            }
        }
        return null;
    }

    public void restoreBorrowing(Borrowing borrowing, boolean active) {
        throw new UnsupportedOperationException("TODO L3: Library.restoreBorrowing");
    }

    public boolean queueContains(String bookId, String studentId) {
        if (bookId == null || studentId == null) {
            return false;
        }
        Queue queue = findQueue(bookId.trim());
        return queue != null && queue.contains(studentId.trim());
    }

    public void restoreToQueueFront(String bookId, Student student) {
        throw new UnsupportedOperationException("TODO L3: Library.restoreToQueueFront");
    }
}
