package com.melaniia.library.services;


import com.melaniia.library.domain.entities.AuthorEntity;

import java.util.List;
import java.util.Optional;

public interface AuthorService {
    AuthorEntity saveAuthor(AuthorEntity author);
    List<AuthorEntity> listAuthors();
    Optional<AuthorEntity> findAuthorById(Long id);
    boolean isExist(Long id);
    void deleteAuthor(Long id);
    AuthorEntity partialUpdate(Long id, AuthorEntity author);
}
