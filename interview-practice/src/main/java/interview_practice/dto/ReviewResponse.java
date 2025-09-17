package interview_practice.dto;

import interview_practice.model.Movie;
import interview_practice.model.Review;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class ReviewResponse {
    private Long id;
    private Movie movie;
    private Integer rating;
    private String comment;
    private String reviewerName;

    public static ReviewResponse FromEntity(Review review) {
        ReviewResponse dto = new ReviewResponse();
        dto.setId(review.getId());
        dto.setMovie(review.getMovie());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setReviewerName(review.getReviewerName());
        return dto;
    }
}
