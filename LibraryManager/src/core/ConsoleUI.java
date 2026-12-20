package core;

import java.util.Scanner;

/**
 * واجهة سطر الأوامر — القائمة 0–13.
 * المالك: Ibrahim (M2) — المهام M2.4–M2.7.
 *
 * ملاحظة: رسائل الـ Console بالإنجليزية (ASCII) لأن Windows CMD لا يعرض
 * العربية بشكل صحيح بدون إعداد code page وUTF-8. الكود نفسه يبقى إنجليزيًا.
 *
 * TODO: اربط كل خيار بالدالة الصحيحة في Library.
 */
public class ConsoleUI {
    private final Library library = new Library();
    private final Scanner scanner = new Scanner(System.in);

    private static final String LINE = "=".repeat(64);

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Select an option [0-13]: ");
            if (!scanner.hasNextLine()) return;
            String line = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 0 to 13.");
                continue;
            }
            if (choice == 0) {
                running = false;
                System.out.println("\nGoodbye.");
            } else {
                handle(choice);
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("                       LIBRARY MANAGER");
        System.out.println(LINE);

        printSection("BOOKS & CATALOG");
        printItem(1, "Add book");
        printItem(2, "Update book");
        printItem(3, "Delete book");
        printItem(4, "Show catalog");

        printSection("STUDENTS & CIRCULATION");
        printItem(5, "Register student");
        printItem(6, "Borrow book");
        printItem(7, "Return book");

        printSection("HISTORY & RECOVERY");
        printItem(8, "History  (Next / Previous)");
        printItem(9, "Undo last operation");
        printItem(10, "Service request  (employee rotation)");

        printSection("SEARCH & REPORTS");
        printItem(11, "Search by Book ID  (Linear / Binary / BST)");
        printItem(12, "Search by ISBN  (Hash Table)");
        printItem(13, "Performance comparison + sorting");

        System.out.println();
        System.out.println("  " + "-".repeat(60));
        printItem(0, "Exit");
        System.out.println(LINE);
    }

    private void printSection(String title) {
        System.out.println();
        System.out.println("  " + title);
        System.out.println("  " + "-".repeat(title.length()));
    }

    private void printItem(int number, String label) {
        System.out.printf("  %2d.  %s%n", number, label);
    }

    private void addBook() {
        System.out.print("Book ID: ");
        String bookId = scanner.nextLine().trim();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        int copies;
        while (true) {
            System.out.print("Copies: ");
            if (!scanner.hasNextLine()) return;
            try {
                copies = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number of copies. Try again.");
            }
        }
        boolean added = library.addBook(bookId, isbn, title, author, copies);
        if (added) {
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Failed: check empty fields, duplicate ID/ISBN, or invalid copies.");
        }
    }

    private void showCatalog() {
        library.printCatalog();
    }

    private void handle(int choice) {
        try {
            switch (choice) {
                case 1: addBook(); break;
                case 4: showCatalog(); break;
                case 2: case 3: case 5:
                case 6: case 7: case 8: case 9: case 10:
                case 11: case 12: case 13:
                    System.out.println("TODO M2.4: option " + choice + " is not connected yet.");
                    break;
                default:
                    System.out.println("Unknown option.");
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("Not ready yet: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
