package objectOrientedProgrammingFundamentals.JavaConstructors.AccessModifiers;

/*
Access Modifiers - 2. Book Library System
Book with public ISBN, protected title, private author; author getter/setter and EBook
subclass accessing ISBN and title.

Hint =>
Use super(...) and expose author strictly through methods.

Explanation =>
Demonstrates controlled encapsulation for author alongside subclass visibility for ISBN and title.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class BookAccessModifiersDemo {
    static class Book {
        public String isbn;
        protected String title;
        private String author;

        public Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
        }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
    }

    static class EBook extends Book {
        public EBook(String isbn, String title, String author) {
            super(isbn, title, author);
        }

        public void displayEBook() {
            System.out.println("ISBN: " + isbn + " | Title: " + title + " | Author: " + getAuthor());
        }
    }

    public static void main(String[] args) {
        EBook ebook = new EBook("978-0134685991", "Effective Java", "Joshua Bloch");
        ebook.displayEBook();
    }
}
