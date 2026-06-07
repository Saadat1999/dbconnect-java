package com.bootcamp.dbconnect.service.impl;

import com.bootcamp.dbconnect.model.dto.BookDto;
import com.bootcamp.dbconnect.model.entity.BookEntity;
import com.bootcamp.dbconnect.repository.BookRepository;
import com.bootcamp.dbconnect.service.BookService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    @Override
    public List<BookDto> getAllBooks() {
        return mapToBookDto();
    }

    @Override
    public BookDto getBookById(Integer id) {
        var bookFound = bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Book not found"));
        return new BookDto(bookFound.getId(), bookFound.getName(), bookFound.getAuthor());
    }

    @Override
    public BookDto getBookByName(String name) {
        var book = bookRepository.findByName(name).orElseThrow(() -> new NoSuchElementException("Book not found"));

        return new BookDto(book.getId(), book.getName(), book.getAuthor());
    }

    @Override
    public void save(BookDto book) {
        bookRepository.save(new BookEntity(book.id(), book.name(), book.author()));
    }

    @Override
    public void saveAll(List<BookDto> books) {
        bookRepository.saveAll(books.stream()
                .map(bookDto -> BookEntity.builder()
                        .id(bookDto.id())
                        .name(bookDto.name())
                        .author(bookDto.author())
                        .build())
                .toList());
    }

    @Override
    public void updateBookDetails(BookDto book) {
        BookEntity bookForUpdate = bookRepository.findById(book.id())
                .orElseThrow(() -> new NoSuchElementException("Book not found"));

        bookForUpdate.setName(book.name());
        bookForUpdate.setAuthor(book.author());

        bookRepository.save(bookForUpdate);
    }

    @Override
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

    private List<BookDto> mapToBookDto() {
        return bookRepository.findAll().stream()
                .map(entity -> new BookDto(entity.getId(), entity.getName(), entity.getAuthor()))
                .toList();
    }
}
