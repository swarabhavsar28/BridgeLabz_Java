package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 2: Library Management System
Demonstrate static libraryName & displayLibraryName(), this in constructor, final isbn,
and instanceof validation before displaying details.

Hint =>
Keep isbn final, use this for title/author/isbn, and check instanceof Book before printing.

Explanation =>
Encapsulates a library Book with shared library branding, immutable ISBN, and safe
type-checked display.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class LibraryManagementDemo {
    static class Book {
        private static String libraryName = "Central City Library";

        private final String isbn;
        private String title;
        private String author;

        public Book(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
        }

        public static void displayLibraryName() {
            System.out.println("Library: " + libraryName);
        }

        public static void displayIfBook(Object candidate) {
            if (candidate instanceof Book book) {
                System.out.printf("ISBN: %s | Title: %s | Author: %s%n",
                        book.isbn, book.title, book.author);
            } else {
                System.out.println("Object is not a Book instance.");
            }
        }
    }

    public static void main(String[] args) {
        Book.displayLibraryName();
        Book book = new Book("Java Concurrency in Practice", "Brian Goetz", "978-0321349606");
        Book.displayIfBook(book);
        Book.displayIfBook(42);
    }
}