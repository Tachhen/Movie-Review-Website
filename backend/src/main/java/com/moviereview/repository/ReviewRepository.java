package com.moviereview.repository;

import com.moviereview.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByMovieId(String movieId);
    List<Review> findByUserId(Long userId);

}