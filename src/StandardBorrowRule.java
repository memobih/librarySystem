public class StandardBorrowRule implements BorrowRule {
    @Override
    public boolean canBorrow(Book book, User user) {
        if (!book.isAvailable()) {
            return false;
        }
        if (book instanceof HistoricalBook && !user.isPremium()) {
            return false;
        }
        return true;
    }
}
