package com.bookreview.bookReview.controller;

import com.bookreview.bookReview.dto.ReviewDTO;
import com.bookreview.bookReview.entity.Review;
import com.bookreview.bookReview.service.ReviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

   
    @PostMapping(
    	    value = "/book/{bookId}",
    	    consumes = "application/json",
    	    produces = "application/json"
    	)
    	public Review addReview(@PathVariable Long bookId, @RequestBody ReviewDTO dto) {
    	    dto.setBookId(bookId);
    	    return reviewService.addReview(dto);
    	}


    
    @GetMapping("/book/{bookId}")
    public List<Review> getReviewsByBookId(@PathVariable Long bookId) {
        return reviewService.getReviewsByBookId(bookId);
    }
}
