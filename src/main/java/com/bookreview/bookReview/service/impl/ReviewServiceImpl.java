package com.bookreview.bookReview.service.impl;

import com.bookreview.bookReview.dto.ReviewDTO;
import com.bookreview.bookReview.entity.Book;
import com.bookreview.bookReview.entity.Review;
import com.bookreview.bookReview.exception.ResourceNotFoundException;
import com.bookreview.bookReview.repository.BookRepository;
import com.bookreview.bookReview.repository.ReviewRepository;
import com.bookreview.bookReview.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, BookRepository bookRepository) {
        this.reviewRepository = reviewRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public Review addReview(ReviewDTO dto) {
        
        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + dto.getBookId()));

        
        Review review = new Review();
        review.setReviewerName(dto.getReviewerName());
        review.setComment(dto.getComment());
        review.setRating(dto.getRating());
        review.setBook(book);

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByBookId(Long bookId) {
        return reviewRepository.findByBookId(bookId);
    }
}
