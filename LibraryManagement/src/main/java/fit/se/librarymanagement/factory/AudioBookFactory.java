package fit.se.librarymanagement.factory;


import fit.se.librarymanagement.model.AudioBook;
import fit.se.librarymanagement.model.Book;

public class AudioBookFactory implements BookFactory {
    @Override
    public Book createBook(Long id, String title, String author, String genre, Object... args) {
        int duration = (int) args[0];
        return new AudioBook(id, title, author, genre, duration);
    }
}