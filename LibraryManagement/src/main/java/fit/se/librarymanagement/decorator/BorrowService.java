package fit.se.librarymanagement.decorator;


public interface BorrowService {
    String borrow(Long bookId, Long userId);
    String getDescription();
    int getDuration();
}