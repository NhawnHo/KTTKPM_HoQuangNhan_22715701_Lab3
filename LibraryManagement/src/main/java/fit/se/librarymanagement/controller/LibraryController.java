package fit.se.librarymanagement.controller;

import fit.se.librarymanagement.model.Book;
import fit.se.librarymanagement.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Map<String, Object> request) {
        String type = (String) request.get("type");
        String title = (String) request.get("title");
        String author = (String) request.get("author");
        String genre = (String) request.get("genre");

        Book book;
        switch (type.toLowerCase()) {
            case "paper":
                book = libraryService.addBook(type, title, author, genre,
                        ((Number) request.get("pages")).intValue());
                break;
            case "ebook":
                book = libraryService.addBook(type, title, author, genre,
                        ((Number) request.get("fileSize")).longValue());
                break;
            case "audio":
                book = libraryService.addBook(type, title, author, genre,
                        ((Number) request.get("duration")).intValue());
                break;
            default:
                return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(book);
    }

    @GetMapping("/books/search")
    public ResponseEntity<List<Book>> searchBooks(
            @RequestParam String strategy,
            @RequestParam String query) {
        List<Book> results = libraryService.searchBooks(strategy, query);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(libraryService.getAllBooks());
    }

    @PostMapping("/borrow/{bookId}/{userId}")
    public ResponseEntity<String> borrowBook(@PathVariable Long bookId, @PathVariable Long userId) {
        String result = libraryService.borrowBook(bookId, userId);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/borrow/extend/{bookId}/{userId}")
    public ResponseEntity<String> borrowBookWithExtend(
            @PathVariable Long bookId,
            @PathVariable Long userId,
            @RequestParam int extraDays) {
        String result = libraryService.borrowBookWithExtend(bookId, userId, extraDays);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/borrow/special/{bookId}/{userId}")
    public ResponseEntity<String> borrowBookWithSpecialEdition(
            @PathVariable Long bookId,
            @PathVariable Long userId,
            @RequestParam String specialFeature) {
        String result = libraryService.borrowBookWithSpecialEdition(bookId, userId, specialFeature);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/borrow/both/{bookId}/{userId}")
    public ResponseEntity<String> borrowBookWithBoth(
            @PathVariable Long bookId,
            @PathVariable Long userId,
            @RequestParam int extraDays,
            @RequestParam String specialFeature) {
        String result = libraryService.borrowBookWithBoth(bookId, userId, extraDays, specialFeature);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/return/{bookId}")
    public ResponseEntity<String> returnBook(@PathVariable Long bookId) {
        boolean success = libraryService.returnBook(bookId);
        if (success) {
            return ResponseEntity.ok("Book returned successfully");
        }
        return ResponseEntity.badRequest().body("Book not found or already available");
    }
}
