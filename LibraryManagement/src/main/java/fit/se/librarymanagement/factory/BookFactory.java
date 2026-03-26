package fit.se.librarymanagement.factory;

import fit.se.librarymanagement.model.Book;


public interface BookFactory {
    Book createBook(Long id, String title, String author, String genre, Object... args);
}
