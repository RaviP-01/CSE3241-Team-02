// Book.java
// This class represents a book in the library with basic details.
public class Book {
    public String bookId;
    public String title;
    public String author;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return bookId + " " + title + " by " + author;
    }
}
