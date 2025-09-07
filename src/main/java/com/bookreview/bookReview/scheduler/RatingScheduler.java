package com.bookreview.bookReview.scheduler;

import com.bookreview.bookReview.entity.Book;
import com.bookreview.bookReview.repository.BookRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RatingScheduler {

    private final BookRepository bookRepository;

    public RatingScheduler(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

  
    @Scheduled(fixedRate = 30000)
    public void printTopRatedBooks() {
        List<Book> books = bookRepository.findAll();
        books.stream()
                .filter(b -> b.getAverageRating() >= 4.0)
                .forEach(b -> System.out.println("Highly Rated Book: " + b.getTitle()));
    }
}
