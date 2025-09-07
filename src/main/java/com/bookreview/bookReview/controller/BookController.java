package com.bookreview.bookReview.controller;

import com.bookreview.bookReview.entity.Book;
import com.bookreview.bookReview.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

  
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

   
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
}
