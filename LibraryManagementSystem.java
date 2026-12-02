
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    static Scanner input = new Scanner(System.in);

    // Store book objects
    static ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {

        int choice;
		
		// Load saved books
		FileManager.loadBooks(books);

        do {
            System.out.println("\n==============================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
					borrowBook();
					break;

                case 5:
					returnBook();
					break;

                case 6:
                    deleteBook();
					break;

                case 7:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
		
		// Save books before closing
		FileManager.saveBooks(books);

        input.close();
    }

    // Add a new book
    static void addBook() {

        System.out.println("\n--- Add New Book ---");

        System.out.print("Enter Book ID: ");
        int id = Integer.parseInt(input.nextLine());

        // Check duplicate ID
        for (Book book : books) {
            if (book.getBookId() == id) {
                System.out.println("This Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author Name: ");
        String author = input.nextLine();

        if (title.trim().isEmpty() || author.trim().isEmpty()) {
            System.out.println("Title and author cannot be empty!");
            return;
        }

        Book newBook = new Book(id, title, author);

        books.add(newBook);

        System.out.println("Book added successfully!");
    }

    // View all books
    static void viewBooks() {

        System.out.println("\n--- All Books ---");

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Book book : books) {
            System.out.println("----------------------");
            book.displayBook();
        }
    }

    // Search a book
    static void searchBook() {

        System.out.println("\n--- Search Book ---");

        System.out.print("Enter Book ID or Title: ");
        String search = input.nextLine().trim();

        boolean found = false;

        for (Book book : books) {

            if (String.valueOf(book.getBookId()).equals(search)
                    || book.getBookTitle().toLowerCase()
                    .contains(search.toLowerCase())) {

                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }
	
	// Borrow a book
	static void borrowBook() {

		System.out.println("\n--- Borrow Book ---");

		System.out.print("Enter Book ID: ");
		int id = Integer.parseInt(input.nextLine());

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				found = true;

				if (book.isAvailable()) {

					book.borrowBook();

					System.out.println("Book borrowed successfully!");

				} else {

					System.out.println("This book is already borrowed!");
				}

				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}
	
	// Return a book
	static void returnBook() {

		System.out.println("\n--- Return Book ---");

		System.out.print("Enter Book ID: ");
		int id = Integer.parseInt(input.nextLine());

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				found = true;

				if (book.isAvailable() == false) {

					book.returnBook();

					System.out.println("Book returned successfully!");

				} else {

					System.out.println("This book is already available!");
				}

				break;
			}
		}

		if (found == false) {
			System.out.println("Book not found!");
		}
	}
	
	// Delete a book
	static void deleteBook() {

		System.out.println("\n--- Delete Book ---");

		System.out.print("Enter Book ID: ");
		int id = Integer.parseInt(input.nextLine());

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				found = true;

				if (book.isAvailable()) {

					books.remove(book);

					System.out.println("Book deleted successfully!");

				} else {

					System.out.println("Cannot delete! This book is borrowed.");
				}

				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}
}
