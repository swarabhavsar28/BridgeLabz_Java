package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
5. Library Management System
Abstract class LibraryItem with Book, Magazine, and DVD subclasses, Reservable interface,
encapsulation of borrower info, and polymorphic management.

Hint =>
Keep borrower details private and expose reservation checks through Reservable.

Explanation =>
Demonstrates polymorphic item handling and reservation state management.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class LibraryManagementSystemDemo {
    interface Reservable {
        boolean reserveItem(String borrowerName);
        boolean checkAvailability();
    }

    static abstract class LibraryItem implements Reservable {
        private final String itemId;
        private String title;
        private String author;
        private String borrowerName;
        private boolean available = true;

        public LibraryItem(String itemId, String title, String author) {
            this.itemId = itemId;
            this.title = title;
            this.author = author;
        }

        public String getItemId() { return itemId; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }

        @Override
        public boolean checkAvailability() {
            return available;
        }

        @Override
        public boolean reserveItem(String borrowerName) {
            if (!available) {
                return false;
            }
            this.borrowerName = borrowerName;
            this.available = false;
            return true;
        }

        public abstract int getLoanDurationDays();

        public void getItemDetails() {
            System.out.printf("[%s] %s by %s | Loan: %d days | Available: %s%n",
                    itemId, title, author, getLoanDurationDays(), available);
        }
    }

    static class Book extends LibraryItem {
        public Book(String itemId, String title, String author) { super(itemId, title, author); }
        @Override public int getLoanDurationDays() { return 21; }
    }

    static class Magazine extends LibraryItem {
        public Magazine(String itemId, String title, String author) { super(itemId, title, author); }
        @Override public int getLoanDurationDays() { return 7; }
    }

    static class DVD extends LibraryItem {
        public DVD(String itemId, String title, String author) { super(itemId, title, author); }
        @Override public int getLoanDurationDays() { return 3; }
    }

    public static void main(String[] args) {
        List<LibraryItem> catalog = List.of(
                new Book("B1", "Clean Architecture", "Robert C. Martin"),
                new Magazine("M1", "IEEE Spectrum", "IEEE"),
                new DVD("D1", "Inception", "Christopher Nolan")
        );

        catalog.get(0).reserveItem("Rohan");
        for (LibraryItem item : catalog) {
            item.getItemDetails();
        }
    }
}
