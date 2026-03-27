public class LibraryService {
    private final BookRepository repository;
    private final BorrowRule borrowRule;

    public LibraryService(BookRepository repository, BorrowRule borrowRule) {
        this.repository = repository;
        this.borrowRule = borrowRule;
    }

    public void addBook(Book book) {
        repository.save(book);
    }

    public void borrowBook(String title, User user) {
        Book book = repository.findByTitle(title)
            .orElseThrow(() -> new IllegalArgumentException("Book not found"));

        if (borrowRule.canBorrow(book, user)) {
            book.setAvailable(false);
            repository.save(book);
        } else {
            throw new IllegalStateException("Borrowing rule violated or book unavailable");
        }
    }

    public void returnBook(String title) {
        Book book = repository.findByTitle(title)
            .orElseThrow(() -> new IllegalArgumentException("Book not found"));

        book.setAvailable(true);
        repository.save(book);
    }
}
