package interview_practice.dto;

import interview_practice.model.Book;

public class BookResponse {
    private Long id;
    private String title;
    private int publishedYear;

    public static BookResponse fromEntity(Book book) {
        BookResponse dto = new BookResponse();
        dto.id = book.getId();
        dto.title = book.getTitle();
        dto.publishedYear = book.getPublishedYear();
        return dto;
    }
}
