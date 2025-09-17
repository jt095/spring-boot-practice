package interview_practice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Entity
@Data
public class Review {
    @GeneratedValue @Id
    private Long id;

    @ManyToOne
    private Movie movie;

    @Min(1)
    @Max(5)
    private Integer rating;
    private String comment;
    private String reviewerName;
}
