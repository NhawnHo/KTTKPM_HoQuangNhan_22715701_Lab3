package fit.se.librarymanagement.decorator;


public abstract class BorrowDecorator implements BorrowService {
    protected final BorrowService borrowService;

    public BorrowDecorator(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @Override
    public String borrow(Long bookId, Long userId) {
        return borrowService.borrow(bookId, userId);
    }

    @Override
    public String getDescription() {
        return borrowService.getDescription();
    }

    @Override
    public int getDuration() {
        return borrowService.getDuration();
    }
}