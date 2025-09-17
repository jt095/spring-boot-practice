package interview_practice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Book {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private int publishedYear;

    @ManyToOne
    private Author author;
}
