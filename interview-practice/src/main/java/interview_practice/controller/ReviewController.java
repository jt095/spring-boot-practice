package interview_practice.controller;

import interview_practice.dto.ReviewResponse;
import interview_practice.dto.UpdateReviewRequest;
import interview_practice.model.Review;
import interview_practice.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/movies/{movieId}/reviews")
    ResponseEntity<ReviewResponse> addReview(@PathVariable Long movieId, @RequestBody Review review) {
        Review savedReview = reviewService.addReview(movieId, review);
        if (savedReview == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ReviewResponse.FromEntity(savedReview));
    }

    @GetMapping("/movies/{movieId}/reviews")
    ResponseEntity<List<ReviewResponse>> getReviewsForMovie(@PathVariable Long movieId) {
        List<Review> reviews = reviewService.getReviewsForMovie(movieId);
        if (reviews == null) {
            return ResponseEntity.notFound().build();
        }

        List<ReviewResponse> reviewsResponse = new ArrayList<>();
        for (Review review : reviews) {
            ReviewResponse resp = ReviewResponse.FromEntity(review);
            reviewsResponse.add(resp);
        }

        return ResponseEntity.ok(reviewsResponse);
    }

    @PatchMapping("/reviews/{id}")
    ResponseEntity<ReviewResponse> updateReview(@PathVariable Long reviewId, @RequestBody UpdateReviewRequest request) {
        Review savedReview = reviewService.updateReview(reviewId, request);
        if (savedReview == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ReviewResponse.FromEntity(savedReview));
    }

    @DeleteMapping("/reviews/{id}")
    ResponseEntity<ReviewResponse> deleteReview(@PathVariable Long reviewId) {
        if (reviewService.deleteReview(reviewId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
