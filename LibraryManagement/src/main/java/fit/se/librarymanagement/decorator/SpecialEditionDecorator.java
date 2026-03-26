package fit.se.librarymanagement.decorator;

public class SpecialEditionDecorator extends BorrowDecorator {
    private final String specialFeature;

    public SpecialEditionDecorator(BorrowService borrowService, String specialFeature) {
        super(borrowService);
        this.specialFeature = specialFeature;
    }

    @Override
    public String borrow(Long bookId, Long userId) {
        String result = super.borrow(bookId, userId);
        return result + " with special edition: " + specialFeature;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Special Edition (" + specialFeature + ")";
    }
}