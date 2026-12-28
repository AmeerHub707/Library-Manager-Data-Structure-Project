package algorithms;

import model.Book;

/**
 * البحث الخطي والثنائي.
 * المالك: Mostafa (M3) — المهمة M3.4.
 */
public class SearchAlgorithms {

    public static Book linearById(Book[] books, String bookId, PerformanceTracker tracker) {
        if (books == null || bookId == null) {
            return null;
        }
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                continue;
            }
            if (tracker != null) {
                tracker.countComparison();
            }
            if (bookId.equals(books[i].getBookId())) {
                return books[i];
            }
        }
        return null;
    }

    public static Book linearByIsbn(Book[] books, String isbn, PerformanceTracker tracker) {
        if (books == null || isbn == null) {
            return null;
        }
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                continue;
            }
            if (tracker != null) {
                tracker.countComparison();
            }
            if (isbn.equals(books[i].getIsbn())) {
                return books[i];
            }
        }
        return null;
    }

    /** المصفوفة لازم تكون مرتبة تصاعديًا حسب bookId. */
    public static Book binaryById(Book[] sortedById, String bookId, PerformanceTracker tracker) {
        if (sortedById == null || bookId == null) {
            return null;
        }
        int low = 0;
        int high = sortedById.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            Book current = sortedById[mid];
            if (current == null) {
                high = mid - 1; // الترتيب يضع null في الآخر
                continue;
            }
            if (tracker != null) {
                tracker.countComparison();
            }
            int cmp = bookId.compareTo(current.getBookId());
            if (cmp == 0) {
                return current;
            }
            if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return null;
    }
}
