package com.bookreview.bookReview.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;


@Entity
@Table(name = "review")   
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comment;
    private int rating;

    @Column(name = "reviewer_name")
    private String reviewerName;

    
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false) // FK in MySQL
    @JsonBackReference
    private Book book;

    public Review() {
    }

    public Review(String comment, int rating, String reviewerName, Book book) {
        this.comment = comment;
        this.rating = rating;
        this.reviewerName = reviewerName;
        this.book = book;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
