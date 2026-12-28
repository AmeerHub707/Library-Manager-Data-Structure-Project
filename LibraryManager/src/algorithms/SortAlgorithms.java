package algorithms;

import model.Book;

/**
 * خوارزميات الترتيب الثلاث — تصاعديًا حسب bookId.
 * المالك: Mostafa (M3) — المهمة M3.5.
 *
 * قاعدة: كل خوارزمية تستقبل نسخة جديدة من المصفوفة.
 */
public class SortAlgorithms {

    public static void insertionSort(Book[] books, PerformanceTracker tracker) {
        if (books == null || books.length < 2) {
            return;
        }
        for (int i = 1; i < books.length; i++) {
            Book key = books[i];
            int j = i - 1;
            while (j >= 0 && compare(books[j], key, tracker) > 0) {
                books[j + 1] = books[j];
                j--;
            }
            books[j + 1] = key;
        }
    }

    public static void selectionSort(Book[] books, PerformanceTracker tracker) {
        if (books == null || books.length < 2) {
            return;
        }
        for (int i = 0; i < books.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < books.length; j++) {
                if (compare(books[j], books[min], tracker) < 0) {
                    min = j;
                }
            }
            if (min != i) {
                swap(books, i, min);
            }
        }
    }

    public static void quickSort(Book[] books, PerformanceTracker tracker) {
        if (books == null || books.length < 2) {
            return;
        }
        quickSort(books, 0, books.length - 1, tracker);
    }

    private static void quickSort(Book[] books, int low, int high, PerformanceTracker tracker) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(books, low, high, tracker);
        quickSort(books, low, pivotIndex - 1, tracker);
        quickSort(books, pivotIndex + 1, high, tracker);
    }

    // المحور من الوسط حتى لا تكون المصفوفة المرتبة أسوأ حالة
    private static int partition(Book[] books, int low, int high, PerformanceTracker tracker) {
        swap(books, low + (high - low) / 2, high);
        Book pivot = books[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (compare(books[j], pivot, tracker) < 0) {
                swap(books, i, j);
                i++;
            }
        }
        swap(books, i, high);
        return i;
    }

    // يقارن حسب bookId ويحسب المقارنة، و null يذهب إلى الآخر
    private static int compare(Book a, Book b, PerformanceTracker tracker) {
        if (a == null || b == null) {
            return a == b ? 0 : (a == null ? 1 : -1);
        }
        if (tracker != null) {
            tracker.countComparison();
        }
        return a.getBookId().compareTo(b.getBookId());
    }

    private static void swap(Book[] books, int i, int j) {
        Book temp = books[i];
        books[i] = books[j];
        books[j] = temp;
    }
}
