package model;

/**
 * لقطة Undo كاملة — تُخزَّن في Stack.
 * المالك: Amir (L) — المهمة L3، ويُستخدم من Mohanned (M1.6).
 */
public class OperationMemento {
    public static final String BORROW = "BORROW";
    public static final String RETURN_WITH_HANDOFF = "RETURN_WITH_HANDOFF";

    private final String type;
    private final Borrowing borrowing;
    private final Book book;
    private final int availableBefore;

    private Borrowing newBorrowing;
    private Student handedToStudent;
    private boolean hadQueueHandoff;

    public OperationMemento(String type, Borrowing borrowing, Book book, int availableBefore) {
        this.type = type;
        this.borrowing = borrowing;
        this.book = book;
        this.availableBefore = availableBefore;
    }

    public void setHandoff(Borrowing newBorrowing, Student student, boolean hadQueueHandoff) {
        this.newBorrowing = newBorrowing;
        this.handedToStudent = student;
        this.hadQueueHandoff = hadQueueHandoff;
    }

    public String getType() { return type; }
    public Borrowing getBorrowing() { return borrowing; }
    public Book getBook() { return book; }
    public int getAvailableBefore() { return availableBefore; }
    public Borrowing getNewBorrowing() { return newBorrowing; }
    public Student getHandedToStudent() { return handedToStudent; }
    public boolean hasHandoff() { return hadQueueHandoff; }
}
