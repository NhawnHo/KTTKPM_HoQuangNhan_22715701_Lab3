package fit.se.librarymanagement.strategy;


import fit.se.librarymanagement.model.Book;

import java.util.List;

public interface SearchStrategy {
    List<Book> search(List<Book> books, String query);
}