package fit.se.librarymanagement.decorator;

public class ExtendBorrowDecorator extends BorrowDecorator {
    private final int extraDays;

    public ExtendBorrowDecorator(BorrowService borrowService, int extraDays) {
        super(borrowService);
        this.extraDays = extraDays;
    }

    @Override
    public String borrow(Long bookId, Long userId) {
        String result = super.borrow(bookId, userId);
        return result + " with extension of " + extraDays + " days";
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + extended " + extraDays + " days";
    }

    @Override
    public int getDuration() {
        return super.getDuration() + extraDays;
    }
}