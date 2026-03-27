import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> storage = new ConcurrentHashMap<>();

    @Override
    public void save(Book book) {
        storage.put(book.getTitle(), book);
    }

    @Override
    public Optional<Book> findByTitle(String title) {
        return Optional.ofNullable(storage.get(title));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }
}
