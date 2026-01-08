package com.moviereview.service;

import com.moviereview.model.Review;
import com.moviereview.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {
    
    private final ReviewRepository reviewRepository;
    
    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }
    
    public Review saveReview(Review review) {
       
        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new RuntimeException("Rating must be 1-5");
        }
        return reviewRepository.save(review);
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }
    

    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    public List<Review> getReviewsByMovieId(String movieId) {
        return reviewRepository.findByMovieId(movieId);
    }

    public List<Review> getReviewsByUserId(Long userId) {
        return reviewRepository.findByUserId(userId);
    }
    

    public Review updateReview(Long id, Review reviewDetails) {
        Review review = getReviewById(id);
        

        if (reviewDetails.getRating() != null) {
            if (reviewDetails.getRating() < 1 || reviewDetails.getRating() > 5) {
                throw new RuntimeException("Rating must be 1-5");
            }
            review.setRating(reviewDetails.getRating());
        }
        
        if (reviewDetails.getReviewText() != null) {
            review.setReviewText(reviewDetails.getReviewText());
        }
        
        return reviewRepository.save(review);
    }
    
  
    public void deleteReview(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Review not found");
        }
        reviewRepository.deleteById(id);
    }
    
    public double getAverageRating(String movieId) {
        List<Review> reviews = getReviewsByMovieId(movieId);
        
        if (reviews.isEmpty()) {
            return 0.0;
        }
        
        double total = 0;
        for (Review review : reviews) {
            total += review.getRating();
        }
        
        return total / reviews.size();
    }
    
    public boolean hasUserReviewedMovie(Long userId, String movieId) {
        List<Review> userReviews = getReviewsByUserId(userId);
        for (Review review : userReviews) {
            if (review.getMovieId().equals(movieId)) {
                return true;
            }
        }
        return false;
    }
}