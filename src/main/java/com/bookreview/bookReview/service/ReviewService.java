package com.bookreview.bookReview.service;

import com.bookreview.bookReview.dto.ReviewDTO;
import com.bookreview.bookReview.entity.Review;

import java.util.List;

public interface ReviewService {
    Review addReview(ReviewDTO dto);
    List<Review> getReviewsByBookId(Long bookId);
}
