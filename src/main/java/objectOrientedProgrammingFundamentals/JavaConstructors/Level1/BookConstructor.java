package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 1. Book Class (Default and Parameterized Constructors)
Create a Book class with attributes title, author, and price. Provide both default and
parameterized constructors.

Hint =>
Use this keyword to resolve shadowing and keep constructors simple.

Explanation =>
Demonstrates constructor overloading on Book with default and parameterized initializers.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class BookConstructor {
    static class Book {
        private String title;
        private String author;
        private double price;

        public Book() {
            this("Untitled", "Unknown", 0.0);
        }

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = Math.max(0.0, price);
        }

        public void displayBook() {
            System.out.printf("Book: %s | Author: %s | Price: %.2f%n", title, author, price);
        }
    }

    public static void main(String[] args) {
        Book defaultBook = new Book();
        Book customBook = new Book("Effective Java", "Joshua Bloch", 799.0);
        defaultBook.displayBook();
        customBook.displayBook();
    }
}
