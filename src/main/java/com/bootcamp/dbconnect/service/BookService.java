package com.bootcamp.dbconnect.service;

import com.bootcamp.dbconnect.model.dto.BookDto;

import java.util.List;

public interface BookService {
    List<BookDto> getAllBooks();
    BookDto getBookById(Integer id);
    BookDto getBookByName(String name);
    void save(BookDto book);
    void saveAll(List<BookDto> books);
    void updateBookDetails(BookDto book);
    void deleteBook(Integer id);
}
