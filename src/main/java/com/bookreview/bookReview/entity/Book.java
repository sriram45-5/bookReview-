package com.bookreview.bookReview.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "book")   
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(nullable = false)  
    private String title;

    @Column(nullable = false)  
    private String author;

    @Column(name = "average_rating")  
    private Double averageRating;

    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews;

    
    public Book() {
    }

    public Book(String title, String author, Double averageRating) {
        this.title = title;
        this.author = author;
        this.averageRating = averageRating;
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(Double averageRating) {
        this.averageRating = averageRating;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
