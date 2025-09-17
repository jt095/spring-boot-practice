package interview_practice.service;

import interview_practice.dto.AddBookRequest;
import interview_practice.model.Author;
import interview_practice.model.Book;
import interview_practice.repositories.AuthorRepository;
import interview_practice.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private AuthorRepository authorRepo;

    public Book addBook(AddBookRequest bookRequest) {
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setPublishedYear(bookRequest.getPublishedYear());

        return bookRepo.save(book);
    }

    public List<Book> findBookByAuthor(String authorName) {
        return bookRepo.findByAuthorName(authorName);
    }

    public Book assignAuthorToBook(Long bookId, Long authorId) {
        Optional<Book> book = bookRepo.findById(bookId);
        if (book.isPresent()) {
            Optional<Author> author = authorRepo.findById(authorId);
            if (author.isPresent()) {
                book.get().setAuthor(author.get());
                return bookRepo.save(book.get());
            } else {
                System.out.println("Author not found: " + authorId);
                return null;
            }
        } else {
            System.out.println("Book not found: " + bookId);
            return null;
        }
    }
}
