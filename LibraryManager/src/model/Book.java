package model;

/**
 * نموذج الكتاب.
 * المالك: Amir (L) — المهمة L2.
 * ملاحظة: bookId و isbn لا يتغيران بعد الإنشاء.
 */
public class Book {
    private String bookId;
    private String isbn;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String bookId, String isbn, String title, String author, int totalCopies) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getBookId() { return bookId; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }

    /** يُستخدم من Library فقط بعد التحقق من صحة العملية. */
    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    @Override
    public String toString() {
        return bookId + " | " + isbn + " | " + title + " | " + author
                + " | copies=" + availableCopies + "/" + totalCopies;
    }
}
