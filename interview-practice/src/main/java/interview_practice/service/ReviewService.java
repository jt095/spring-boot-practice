package interview_practice.service;

import interview_practice.dto.UpdateReviewRequest;
import interview_practice.model.Movie;
import interview_practice.model.Review;
import interview_practice.repositories.MovieRepository;
import interview_practice.repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    ReviewRepository reviewRepo;

    @Autowired
    MovieRepository movieRepo;

    public Review addReview(Long movieId, Review review) {
        Optional<Movie> movie = movieRepo.findById(movieId);
        if (movie.isPresent()) {
            review.setMovie(movie.get());
            return reviewRepo.save(review);
        }
            System.out.println("Movie does not exist: " + movieId);
            return null;
    }

    public List<Review> getReviewsForMovie(Long movieId) {
        Optional<Movie> movie = movieRepo.findById(movieId);
        if (movie.isPresent()) {
            return movie.get().getReviews();
        }
        System.out.println("Movie does not exist: " + movieId);
        return null;
    }

    public Review updateReview(Long reviewId, UpdateReviewRequest reviewRequest) {
        return reviewRepo.findById(reviewId)
            .map(existing -> {
                if (reviewRequest.getComment() != null) existing.setComment(reviewRequest.getComment());
                if (reviewRequest.getReviewerName() != null) existing.setReviewerName(reviewRequest.getReviewerName());
                if (reviewRequest.getRating() != null) existing.setRating(reviewRequest.getRating());
                return reviewRepo.save(existing);
            })
            .orElse(null);
    }

    public boolean deleteReview(Long reviewId) {
        Optional<Review> review = reviewRepo.findById(reviewId);
        if (review.isPresent()) {
            reviewRepo.deleteById(reviewId);
            return true;
        }
        System.out.println("Review does not exist: " + reviewId);
        return false;
    }
}
