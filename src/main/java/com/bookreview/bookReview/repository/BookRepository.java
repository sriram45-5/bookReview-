package com.bookreview.bookReview.repository;

import com.bookreview.bookReview.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
