package com.melaniia.library;

import com.melaniia.library.domain.entities.AuthorEntity;
import com.melaniia.library.domain.entities.BookEntity;

public final class TestDataUtil  {
    private TestDataUtil(){

    }

    public static AuthorEntity createTestAuthorA() {
        return AuthorEntity.builder()
                .name("Kropotkin")
                .age(30)
                .build();
    }
    public static AuthorEntity createTestAuthorB() {
        return AuthorEntity.builder()
                .name("Pushkin")
                .age(20)
                .build();
    }
    public static AuthorEntity createTestAuthorC() {
        return AuthorEntity.builder()
                .name("Esenin")
                .age(25)
                .build();
    }

    public static BookEntity createTestBookA(final AuthorEntity author) {
        return BookEntity.builder()
                .title("Anarchy")
                .isbn("123-4-5678")
                .author(author)
                .build();
    }
    public static BookEntity createTestBookB(final AuthorEntity author) {
        return BookEntity.builder()
                .title("Poltava")
                .isbn("123-6-5678")
                .author(author)
                .build();
    }
    public static BookEntity createTestBookC(final AuthorEntity author) {
        return BookEntity.builder()
                .title("The Dark Man")
                .isbn("123-5-5678")
                .author(author)
                .build();
    }
}
