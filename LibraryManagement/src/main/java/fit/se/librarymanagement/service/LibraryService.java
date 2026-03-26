package fit.se.librarymanagement.service;

import fit.se.librarymanagement.decorator.BaseBorrow;
import fit.se.librarymanagement.decorator.BorrowService;
import fit.se.librarymanagement.decorator.ExtendBorrowDecorator;
import fit.se.librarymanagement.decorator.SpecialEditionDecorator;
import fit.se.librarymanagement.factory.AudioBookFactory;
import fit.se.librarymanagement.factory.BookFactory;
import fit.se.librarymanagement.factory.EBookFactory;
import fit.se.librarymanagement.factory.PaperBookFactory;
import fit.se.librarymanagement.model.Book;
import fit.se.librarymanagement.observer.MemberObserver;
import fit.se.librarymanagement.observer.StaffObserver;
import fit.se.librarymanagement.singleton.Library;
import fit.se.librarymanagement.strategy.SearchByAuthor;
import fit.se.librarymanagement.strategy.SearchByGenre;
import fit.se.librarymanagement.strategy.SearchByTitle;
import fit.se.librarymanagement.strategy.SearchStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LibraryService {
    private final Library library;
    private final Map<String, SearchStrategy> searchStrategies;
    private final Map<String, BookFactory> bookFactories;
    private final BaseBorrow baseBorrow;

    @Autowired
    public LibraryService(BaseBorrow baseBorrow,
                          SearchByTitle searchByTitle,
                          SearchByAuthor searchByAuthor,
                          SearchByGenre searchByGenre,
                          StaffObserver staffObserver,
                          MemberObserver memberObserver) {
        this.library = Library.getInstance();
        this.baseBorrow = baseBorrow;

        // Register observers
        library.registerObserver(staffObserver);
        library.registerObserver(memberObserver);

        // Initialize search strategies
        this.searchStrategies = new ConcurrentHashMap<>();
        searchStrategies.put("title", searchByTitle);
        searchStrategies.put("author", searchByAuthor);
        searchStrategies.put("genre", searchByGenre);

        // Initialize factories
        this.bookFactories = new ConcurrentHashMap<>();
        bookFactories.put("paper", new PaperBookFactory());
        bookFactories.put("ebook", new EBookFactory());
        bookFactories.put("audio", new AudioBookFactory());
    }

    public Book addBook(String type, String title, String author, String genre, Object... args) {
        BookFactory factory = bookFactories.get(type.toLowerCase());
        if (factory == null) {
            throw new IllegalArgumentException("Invalid book type: " + type);
        }

        Book book = factory.createBook(null, title, author, genre, args);
        library.addBook(book);
        return book;
    }

    public List<Book> searchBooks(String strategy, String query) {
        SearchStrategy searchStrategy = searchStrategies.get(strategy.toLowerCase());
        if (searchStrategy == null) {
            throw new IllegalArgumentException("Invalid search strategy: " + strategy);
        }
        return searchStrategy.search(library.getAllBooks(), query);
    }

    public String borrowBook(Long bookId, Long userId) {
        return baseBorrow.borrow(bookId, userId);
    }

    public String borrowBookWithExtend(Long bookId, Long userId, int extraDays) {
        BorrowService extendedBorrow = new ExtendBorrowDecorator(baseBorrow, extraDays);
        return extendedBorrow.borrow(bookId, userId);
    }

    public String borrowBookWithSpecialEdition(Long bookId, Long userId, String specialFeature) {
        BorrowService specialEdition = new SpecialEditionDecorator(baseBorrow, specialFeature);
        return specialEdition.borrow(bookId, userId);
    }

    public String borrowBookWithBoth(Long bookId, Long userId, int extraDays, String specialFeature) {
        BorrowService extended = new ExtendBorrowDecorator(baseBorrow, extraDays);
        BorrowService specialEdition = new SpecialEditionDecorator(extended, specialFeature);
        return specialEdition.borrow(bookId, userId);
    }

    public boolean returnBook(Long bookId) {
        return library.returnBook(bookId);
    }

    public List<Book> getAllBooks() {
        return library.getAllBooks();
    }
}