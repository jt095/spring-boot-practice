package interview_practice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UpdateReviewRequest {
    private String comment;
    private String reviewerName;
    @Max(5)
    @Min(1)
    private Integer rating;
}
