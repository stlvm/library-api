package com.melaniia.library.services;

import com.melaniia.library.domain.entities.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookEntity saveBook(BookEntity book);
    Iterable<BookEntity> findAll();
    boolean isExist(String isbn);
    void deleteBook(String isbn);
    BookEntity partialUpdate(String isbn, BookEntity bookEntity);

    Page<BookEntity> findAll(Pageable pageable);
}
