package fit.se.librarymanagement.decorator;


import fit.se.librarymanagement.singleton.Library;
import org.springframework.stereotype.Component;

@Component
public class BaseBorrow implements BorrowService {
    private static final int DEFAULT_DURATION = 14;

    @Override
    public String borrow(Long bookId, Long userId) {
        Library library = Library.getInstance();
        if (library.borrowBook(bookId)) {
            return String.format("User %d borrowed book %d for %d days",
                    userId, bookId, DEFAULT_DURATION);
        }
        return "Book not available or not found";
    }

    @Override
    public String getDescription() {
        return "Standard borrowing (14 days)";
    }

    @Override
    public int getDuration() {
        return DEFAULT_DURATION;
    }
}
