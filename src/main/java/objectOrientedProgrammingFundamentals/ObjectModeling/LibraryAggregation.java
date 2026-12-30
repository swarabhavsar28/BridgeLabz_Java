package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Assisted Problem 1: Library and Books (Aggregation)
Create a Library class containing an ArrayList of Book objects so books can exist independently
and be shared across libraries.

Hint =>
Pass Book instances into Library rather than creating them solely inside it, and display books
per library.

Explanation =>
Demonstrates aggregation between Library and Book with independent book lifecycles.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryAggregation {
    static class Book {
        private final String title;
        private final String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }

        @Override
        public String toString() {
            return "\"" + title + "\" by " + author;
        }
    }

    static class Library {
        private final String name;
        private final List<Book> books = new ArrayList<>();

        public Library(String name) {
            this.name = name;
        }

        public void addBook(Book book) {
            if (book != null && !books.contains(book)) {
                books.add(book);
            }
        }

        public List<Book> getBooks() {
            return Collections.unmodifiableList(books);
        }

        public void displayBooks() {
            System.out.println("Library: " + name);
            for (Book book : books) {
                System.out.println("  - " + book);
            }
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("Clean Code", "Robert C. Martin");
        Book b2 = new Book("Effective Java", "Joshua Bloch");

        Library cityLib = new Library("City Central Library");
        Library campusLib = new Library("SRM Tech Library");

        cityLib.addBook(b1);
        cityLib.addBook(b2);
        campusLib.addBook(b2);

        cityLib.displayBooks();
        campusLib.displayBooks();
    }
}
