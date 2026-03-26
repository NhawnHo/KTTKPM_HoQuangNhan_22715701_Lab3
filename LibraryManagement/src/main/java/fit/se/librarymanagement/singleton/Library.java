package fit.se.librarymanagement.singleton;

import fit.se.librarymanagement.model.Book;
import fit.se.librarymanagement.observer.Observer;
import fit.se.librarymanagement.observer.Subject;
import lombok.Getter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Getter
public class Library implements Subject {
    private static volatile Library instance;
    private final ConcurrentHashMap<Long, Book> books;
    private final List<Observer> observers;
    private final AtomicLong bookIdGenerator;

    private Library() {
        books = new ConcurrentHashMap<>();
        observers = new ArrayList<>();
        bookIdGenerator = new AtomicLong(1);
    }

    public static Library getInstance() {
        if (instance == null) {
            synchronized (Library.class) {
                if (instance == null) {
                    instance = new Library();
                }
            }
        }
        return instance;
    }

    public void addBook(Book book) {
        if (book.getId() == null) {
            book.setId(bookIdGenerator.getAndIncrement());
        }
        books.put(book.getId(), book);
        notifyObservers("New book added: " + book.getTitle());
    }

    public Optional<Book> getBook(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public boolean borrowBook(Long bookId) {
        Book book = books.get(bookId);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            notifyObservers("Book borrowed: " + book.getTitle());
            return true;
        }
        return false;
    }

    public boolean returnBook(Long bookId) {
        Book book = books.get(bookId);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            notifyObservers("Book returned: " + book.getTitle());
            return true;
        }
        return false;
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        observers.forEach(observer -> observer.update(message));
    }
}