package com.melaniia.library.services.impl;

import com.melaniia.library.domain.entities.AuthorEntity;
import com.melaniia.library.repositories.AuthorRepository;
import com.melaniia.library.services.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class AuthorServiceImpl implements AuthorService {
    private AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorEntity saveAuthor(AuthorEntity author) {
        return authorRepository.save(author);
    }

    @Override
    public List<AuthorEntity> listAuthors() {
        return StreamSupport
                .stream(
                        authorRepository.findAll().spliterator(),
                        false)
                .collect(Collectors.toList());
    }


    @Override
    public Optional<AuthorEntity> findAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public boolean isExist(Long id) {
        return authorRepository.existsById(id);
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    public AuthorEntity partialUpdate(Long id, AuthorEntity author) {
        author.setId(id);
        return authorRepository.findById(id).map(authorEntity -> {
            Optional.ofNullable(author.getName()).ifPresent(authorEntity::setName);
            Optional.ofNullable(author.getAge()).ifPresent(authorEntity::setAge);
            return authorRepository.save(authorEntity);
        }).orElseThrow(() -> new RuntimeException("Author doesn't exist"));
    }
}
