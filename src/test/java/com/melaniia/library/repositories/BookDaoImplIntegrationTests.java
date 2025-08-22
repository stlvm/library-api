package com.melaniia.library.repositories;

import com.melaniia.library.TestDataUtil;
import com.melaniia.library.domain.entities.AuthorEntity;
import com.melaniia.library.domain.entities.BookEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
public class BookDaoImplIntegrationTests {
    private BookRepository underTest;
    private AuthorRepository authorDao;

    @Autowired
    public BookDaoImplIntegrationTests(BookRepository underTest, AuthorRepository authorDao) {
        this.underTest = underTest;
        this.authorDao = authorDao;
    }

    @Test
    public void testThatBookCanBeCreatedAndCalled() {
        AuthorEntity author = TestDataUtil.createTestAuthorA();
        authorDao.save(author);

        BookEntity book = TestDataUtil.createTestBookA(author);
        book.setAuthor(author);
        underTest.save(book);

        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndCalled(){
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        AuthorEntity authorC = TestDataUtil.createTestAuthorC();
        authorDao.save(authorA);
        authorDao.save(authorB);
        authorDao.save(authorC);
        BookEntity bookA = TestDataUtil.createTestBookA(authorA);
        BookEntity bookB = TestDataUtil.createTestBookB(authorB);
        BookEntity bookC = TestDataUtil.createTestBookC(authorC);
        underTest.save(bookA);
        underTest.save(bookB);
        underTest.save(bookC);

        Iterable<BookEntity> books = underTest.findAll();
        assertThat(books).hasSize(3)
                .containsExactly(bookA,bookB,bookC);
    }

    @Test
    public void testThatBookCanBeUpdated(){
        AuthorEntity author = TestDataUtil.createTestAuthorA();
        authorDao.save(author);

        BookEntity book = TestDataUtil.createTestBookA(author);
        book.setAuthor(author);
        underTest.save(book);
        book.setTitle("UPDATED");
        underTest.save(book);
        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
     public void testThatBookCanBeDeleted(){
        AuthorEntity author = TestDataUtil.createTestAuthorA();
        authorDao.save(author);
        BookEntity book = TestDataUtil.createTestBookA(author);
        underTest.save(book);
        book.setAuthor(author);

        underTest.deleteById(book.getIsbn());
        Optional<BookEntity> result = underTest.findById(book.getIsbn());
        assertThat(result).isEmpty();
    }
}
