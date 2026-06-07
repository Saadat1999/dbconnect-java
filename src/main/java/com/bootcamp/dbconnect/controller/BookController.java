package com.bootcamp.dbconnect.controller;

import com.bootcamp.dbconnect.model.dto.BookDto;
import com.bootcamp.dbconnect.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/all")
    public List<BookDto> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/name")
    public BookDto getBookByName(@RequestParam String name) {
        return bookService.getBookByName(name);
    }

    @GetMapping("/id")
    public BookDto getBookById(@RequestParam Integer id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/save")
    public void save(@RequestBody BookDto book) {
        bookService.save(book);
    }

    @PutMapping("/update")
    public void updateBookDetails(@RequestBody BookDto book) {
        bookService.updateBookDetails(book);
    }

    @DeleteMapping("/book/{id}")
    public void deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
    }
}
