public class Main {
    public static void main(String[] args) {
        BookRepository bookRepository = new InMemoryBookRepository();
        BorrowRule borrowRule = new StandardBorrowRule();
        LibraryService libraryService = new LibraryService(bookRepository, borrowRule);

        libraryService.addBook(new PhysicalBook("Harry Potter"));
        libraryService.addBook(new HistoricalBook("Lord of the Rings"));
        libraryService.addBook(new EBook("Clean Code"));

        User user = new User("John", true);

        libraryService.borrowBook("Harry Potter", user);
        libraryService.returnBook("Harry Potter");
    }
}
