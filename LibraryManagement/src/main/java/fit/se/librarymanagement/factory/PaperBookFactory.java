package fit.se.librarymanagement.factory;


import fit.se.librarymanagement.model.Book;
import fit.se.librarymanagement.model.PaperBook;

public class PaperBookFactory implements BookFactory {
    @Override
    public Book createBook(Long id, String title, String author, String genre, Object... args) {
        int pages = (int) args[0];
        return new PaperBook(id, title, author, genre, pages);
    }
}