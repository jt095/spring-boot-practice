package interview_practice.controller;

import interview_practice.dto.AddBookRequest;
import interview_practice.dto.BookResponse;
import interview_practice.model.Book;
import interview_practice.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody AddBookRequest bookRequest) {
        Book savedBook = service.addBook(bookRequest);
        BookResponse bookResponse = BookResponse.fromEntity(savedBook);
        URI location = URI.create("/books/" + savedBook.getId());
        return ResponseEntity.created(location).body(bookResponse);
    }

    @GetMapping("/by-author")
    public ResponseEntity<List<BookResponse>> findBookByAuthor(@RequestParam String authorName) {
        List<Book> foundBooks = service.findBookByAuthor(authorName);
        if (foundBooks.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<BookResponse> booksResponse = new ArrayList<>();
        for (Book book : foundBooks) {
            booksResponse.add(BookResponse.fromEntity(book));
        }
        return ResponseEntity.ok(booksResponse);
    }

    @PostMapping("/{id}/assign-author")
    public ResponseEntity<BookResponse> assignAuthorToBook(@PathVariable Long bookId, @RequestBody Long authorId) {
        Book savedBook = service.assignAuthorToBook(bookId, authorId);
        if (savedBook != null) {
            return ResponseEntity.ok(BookResponse.fromEntity(savedBook));
        }
        return ResponseEntity.notFound().build();
    }
}
