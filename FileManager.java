import java.io.*;
import java.util.ArrayList;

public class FileManager {

    static final String FILE_NAME = "books.txt";

    // Save books to file
    public static void saveBooks(ArrayList<Book> books) {

        try {

            FileWriter writer = new FileWriter(FILE_NAME);

            for (Book book : books) {

                writer.write(
                    book.getBookId() + "," +
                    book.getBookTitle() + "," +
                    book.getAuthor() + "," +
                    book.isAvailable() + "\n"
                );
            }

            writer.close();

            System.out.println("Books saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving books!");
        }
    }

    // Load books from file
    public static void loadBooks(ArrayList<Book> books) {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", 4);

                int id = Integer.parseInt(data[0]);
                String title = data[1];
                String author = data[2];
                boolean available = Boolean.parseBoolean(data[3]);

                Book book = new Book(id, title, author);

                if (!available) {
                    book.borrowBook();
                }

                books.add(book);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading books!");
        }
    }
}