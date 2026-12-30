package objectOrientedProgrammingFundamentals.Inheritance;

/*
Single Inheritance - Sample Problem 1: Library Management with Books and Authors
Model Book as the superclass (title, publicationYear) and Author as the subclass (name, bio).

Hint =>
Use super(title, publicationYear) inside Author and override displayInfo() to print both
book and author details.

Explanation =>
Demonstrates single inheritance by extending Book with author-specific attributes.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class BookAuthorSingleInheritance {
    static class Book {
        private String title;
        private int publicationYear;

        public Book(String title, int publicationYear) {
            this.title = title;
            this.publicationYear = publicationYear;
        }

        public void displayInfo() {
            System.out.println("Book: \"" + title + "\" (" + publicationYear + ")");
        }
    }

    static class Author extends Book {
        private String name;
        private String bio;

        public Author(String title, int publicationYear, String name, String bio) {
            super(title, publicationYear);
            this.name = name;
            this.bio = bio;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Author: " + name + " | Bio: " + bio);
        }
    }

    public static void main(String[] args) {
        Author entry = new Author(
                "Effective Java", 2018, "Joshua Bloch", "Former Chief Java Architect at Google."
        );
        entry.displayInfo();
    }
}
