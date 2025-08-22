package com.melaniia.library.controllers;

import com.melaniia.library.domain.dto.BookDto;
import com.melaniia.library.domain.entities.BookEntity;
import com.melaniia.library.mappers.impl.BookMapperImpl;
import com.melaniia.library.services.impl.BookServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookController {
    private BookMapperImpl bookMapper;
    private BookServiceImpl bookService;

    public BookController(BookMapperImpl bookMapper, BookServiceImpl bookService) {
        this.bookMapper = bookMapper;
        this.bookService = bookService;
    }

//    @PostMapping(path = "/books")
//    public BookDto createBook(@RequestBody BookDto bookDto){
//        BookEntity book = bookService.createBook(bookMapper.mapFrom(bookDto));
//        return bookMapper.mapTo(book);
//    }
    @PutMapping(path = "/books/{isbn}")
    public ResponseEntity<BookDto> createUpdateBook(@PathVariable String isbn,
                                                    @RequestBody BookDto bookDto ){
        if (!bookService.isExist(isbn)){
            BookEntity book = bookService.saveBook(bookMapper.mapFrom(bookDto));
            book.setIsbn(isbn) ;
            return new ResponseEntity<>(bookMapper.mapTo(book), HttpStatus.CREATED);
        }
        bookDto.setIsbn(isbn);
        BookEntity updatedBook = bookService.saveBook(bookMapper.mapFrom(bookDto));
        return new ResponseEntity<>(bookMapper.mapTo(updatedBook), HttpStatus.OK);
    }
    @GetMapping(path = "/books")
    public Page<BookDto> listBooks(Pageable pageable){
        Page<BookEntity> books = bookService.findAll(pageable);
        return  books.map(bookMapper::mapTo);
    }
    @DeleteMapping(path = "/books/{isbn}")
    public void deleteBook(@PathVariable("isbn") String isbn){
        bookService.deleteBook(isbn);
    }
    @PatchMapping(path = "/books/{isbn}")
    public ResponseEntity<BookDto> partialUpdateBook(
            @PathVariable("isbn") String isbn,
            @RequestBody BookDto bookDto){
        if(!bookService.isExist(isbn)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        BookEntity updatedBook = bookService.partialUpdate(isbn, bookMapper.mapFrom(bookDto));
        return new ResponseEntity<>(bookMapper.mapTo(updatedBook), HttpStatus.OK);
    }
}

