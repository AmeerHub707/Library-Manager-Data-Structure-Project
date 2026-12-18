package model;

/**
 * نموذج عملية الإعارة/الإرجاع.
 * المالك: Amir (L) — المهمة L2.
 */
public class Borrowing {
    public static final String ACTIVE = "ACTIVE";
    public static final String RETURNED = "RETURNED";

    private final String transactionId;
    private final String studentId;
    private final String bookId;
    private final String borrowingDate;
    private String status;

    public Borrowing(String transactionId, String studentId, String bookId, String borrowingDate) {
        this.transactionId = transactionId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.borrowingDate = borrowingDate;
        this.status = ACTIVE;
    }

    public String getTransactionId() { return transactionId; }
    public String getStudentId() { return studentId; }
    public String getBookId() { return bookId; }
    public String getBorrowingDate() { return borrowingDate; }
    public String getStatus() { return status; }

    public void markReturned() { this.status = RETURNED; }
    public void markActive() { this.status = ACTIVE; }

    public boolean isActive() { return ACTIVE.equals(status); }

    @Override
    public String toString() {
        return transactionId + " | student=" + studentId + " | book=" + bookId
                + " | date=" + borrowingDate + " | " + status;
    }
}
