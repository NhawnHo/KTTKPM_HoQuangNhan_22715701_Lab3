package fit.se.librarymanagement.factory;


import fit.se.librarymanagement.model.Book;
import fit.se.librarymanagement.model.EBook;

public class EBookFactory implements BookFactory {
    @Override
    public Book createBook(Long id, String title, String author, String genre, Object... args) {
        long fileSize = (long) args[0];
        return new EBook(id, title, author, genre, fileSize);
    }
}