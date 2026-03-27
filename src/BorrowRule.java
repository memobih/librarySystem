public interface BorrowRule {
    boolean canBorrow(Book book, User user);
}
