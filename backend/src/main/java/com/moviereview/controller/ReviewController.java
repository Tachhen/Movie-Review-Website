package com.moviereview.controller;

import com.moviereview.dto.ReviewRequest;
import com.moviereview.model.Review;
import com.moviereview.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody ReviewRequest reviewRequest) {
        try {
            // For now, hardcode userId - you'll get this from authentication later
            Long userId = 1L; // Change this to get from logged-in user
            
            Review review = new Review();
            review.setUserId(userId);
            review.setMovieId(reviewRequest.getMovieId());
            review.setMovieTitle(reviewRequest.getMovieTitle());
            review.setMoviePoster(reviewRequest.getMoviePoster());
            review.setDirector(reviewRequest.getDirector());
            review.setRating(reviewRequest.getRating());
            review.setReviewText(reviewRequest.getReviewText());
            
            Review savedReview = reviewService.saveReview(review);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Review created successfully");
            response.put("reviewId", savedReview.getId());
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
        List<Review> reviews = reviewService.getAllReviews();
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getReview(@PathVariable Long id) {
        try {
            Review review = reviewService.getReviewById(id);
            return ResponseEntity.ok(review);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Review>> getReviewsByMovie(@PathVariable String movieId) {
        List<Review> reviews = reviewService.getReviewsByMovieId(movieId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Review>> getReviewsByUser(@PathVariable Long userId) {
        List<Review> reviews = reviewService.getReviewsByUserId(userId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/movie/{movieId}/average")
    public ResponseEntity<Map<String, Double>> getAverageRating(@PathVariable String movieId) {
        double average = reviewService.getAverageRating(movieId);
        Map<String, Double> response = new HashMap<>();
        response.put("averageRating", average);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateReview(@PathVariable Long id, @RequestBody ReviewRequest reviewRequest) {
        try {
            // Create review object with updates
            Review reviewUpdates = new Review();
            reviewUpdates.setRating(reviewRequest.getRating());
            reviewUpdates.setReviewText(reviewRequest.getReviewText());
            
            Review updatedReview = reviewService.updateReview(id, reviewUpdates);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Review updated successfully");
            response.put("reviewId", updatedReview.getId());
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable Long id) {
        try {
            reviewService.deleteReview(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Review deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }
}