package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 5. Library Book System
Create a Book class with attributes title, author, price, and availability. Implement a method
to borrow a book.

Hint =>
Track availability as a boolean and toggle it safely when borrowing.

Explanation =>
Encapsulates library book metadata and enforces borrowing state transitions.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class LibraryBookSystemDemo {
    static class LibraryBook {
        private String title;
        private String author;
        private double price;
        private boolean available;

        public LibraryBook(String title, String author, double price, boolean available) {
            this.title = title;
            this.author = author;
            this.price = Math.max(0.0, price);
            this.available = available;
        }

        public boolean borrowBook() {
            if (!available) {
                System.out.println("\"" + title + "\" is currently unavailable.");
                return false;
            }
            available = false;
            System.out.println("Borrowed \"" + title + "\" by " + author + ".");
            return true;
        }

        public void displayStatus() {
            System.out.printf("Title: %s | Price: %.2f | Available: %s%n", title, price, available);
        }
    }

    public static void main(String[] args) {
        LibraryBook book = new LibraryBook("Design Patterns", "GoF", 950.0, true);
        book.displayStatus();
        book.borrowBook();
        book.borrowBook();
        book.displayStatus();
    }
}
