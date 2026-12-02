
public class Book {

    // Book details
    private int bookId;
    private String bookTitle;
    private String author;
    private boolean available;

    // Constructor
    public Book(int bookId, String bookTitle, String author) {

        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.author = author;
        this.available = true;
    }

    // Get book ID
    public int getBookId() {
        return bookId;
    }

    // Get book title
    public String getBookTitle() {
        return bookTitle;
    }

    // Get author name
    public String getAuthor() {
        return author;
    }

    // Check book availability
    public boolean isAvailable() {
        return available;
    }

    // Borrow book
    public void borrowBook() {
        available = false;
    }

    // Return book
    public void returnBook() {
        available = true;
    }

    // Display book details
    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Author: " + author);

        if (available) {
            System.out.println("Status: Available");
        } else {
            System.out.println("Status: Borrowed");
        }
    }
}
