package interview_practice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Movie {
    @GeneratedValue @Id
    private Long id;

    private String title;
    private String genre;
    private int releaseYear;

    @OneToMany(mappedBy="movie")
    private List<Review> reviews;
}
