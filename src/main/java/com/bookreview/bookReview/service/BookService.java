package com.bookreview.bookReview.service;

import com.bookreview.bookReview.entity.Book;
import java.util.List;

public interface BookService {

    Book addBook(Book book);

    Book getBookById(Long id);

    List<Book> getAllBooks();

    void deleteBook(Long id);
}
