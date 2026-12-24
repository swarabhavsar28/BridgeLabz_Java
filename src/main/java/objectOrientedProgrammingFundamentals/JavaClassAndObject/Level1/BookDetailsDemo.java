package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level1;

/*
Level 1 - 3. Program to Handle Book Details
Create a Book class with attributes title, author, and price. Add a method to display the book details.

Hint =>
Encapsulate title, author, and price with a constructor, getters/setters, and displayDetails().

Explanation =>
Models a Book entity with encapsulated fields and displays its metadata and price.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Book Details demonstration
public class BookDetailsDemo {
    // Encapsulated Book model
    static class Book {
        private String title; // Book title
        private String author; // Author name
        private double price; // Book price

        public Book(String title, String author, double price) {
            this.title = title; // Assign title
            this.author = author; // Assign author
            setPrice(price); // Validate and assign price
        }

        public String getTitle() { return title; } // Read title
        public void setTitle(String title) { this.title = title; } // Update title
        public String getAuthor() { return author; } // Read author
        public void setAuthor(String author) { this.author = author; } // Update author
        public double getPrice() { return price; } // Read price

        public void setPrice(double price) {
            if (price < 0.0) { // Reject negative price
                throw new IllegalArgumentException("Price cannot be negative."); // Guard error
            }
            this.price = price; // Assign price
        }

        public void displayDetails() {
            System.out.println("Title : " + title); // Print title
            System.out.println("Author: " + author); // Print author
            System.out.printf("Price : %.2f%n", price); // Print price
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Book book = new Book("Clean Code", "Robert C. Martin", 599.0); // Create Book instance
        book.displayDetails(); // Display details
    }
}
