package fit.se.librarymanagement.config;

import fit.se.librarymanagement.model.AudioBook;
import fit.se.librarymanagement.model.EBook;
import fit.se.librarymanagement.model.PaperBook;
import fit.se.librarymanagement.singleton.Library;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        Library library = Library.getInstance();

        // Add sample Paper Books
        library.addBook(new PaperBook(1L, "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 180));
        library.addBook(new PaperBook(2L, "To Kill a Mockingbird", "Harper Lee", "Fiction", 281));
        library.addBook(new PaperBook(7L, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 310));
        library.addBook(new PaperBook(10L, "Dune", "Frank Herbert", "Science Fiction", 688));

        // Add sample E-Books
        library.addBook(new EBook(3L, "Digital Fortress", "Dan Brown", "Thriller", 256));
        library.addBook(new EBook(4L, "The Catcher in the Rye", "J.D. Salinger", "Fiction", 214));
        library.addBook(new EBook(8L, "Clean Code", "Robert C. Martin", "Programming", 464));

        // Add sample Audio Books
        library.addBook(new AudioBook(5L, "1984", "George Orwell", "Dystopian", 720));
        library.addBook(new AudioBook(6L, "Pride and Prejudice", "Jane Austen", "Romance", 960));
        library.addBook(new AudioBook(9L, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", 1440));

        System.out.println("Sample data loaded successfully!");
    }
}
