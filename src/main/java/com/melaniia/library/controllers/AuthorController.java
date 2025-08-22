package com.melaniia.library.controllers;

import com.melaniia.library.domain.dto.AuthorDto;
import com.melaniia.library.domain.entities.AuthorEntity;
import com.melaniia.library.mappers.Mapper;
import com.melaniia.library.services.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
public class AuthorController {
    private AuthorService authorService;
    private Mapper<AuthorEntity, AuthorDto> mapper;

    public AuthorController(AuthorService authorService, Mapper<AuthorEntity, AuthorDto> mapper) {
        this.authorService = authorService;
        this.mapper = mapper;
    }

    @PostMapping(path = "/authors")
    public ResponseEntity<AuthorDto> createAuthor(@RequestBody AuthorDto authorDto){
        AuthorEntity author = authorService.saveAuthor(mapper.mapFrom(authorDto));
        return new ResponseEntity<>(mapper.mapTo(author), HttpStatus.CREATED);
    }

    @GetMapping(path = "/authors/{id}")
    public ResponseEntity<AuthorDto> getAuthor(@PathVariable("id") Long id){
        Optional<AuthorEntity> foundAuthor = authorService.findAuthorById(id);
        return foundAuthor.map(authorEntity -> {
            AuthorDto authorDto = mapper.mapTo(authorEntity);
            return  new ResponseEntity<>(authorDto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping(path = "/authors")
    public List<AuthorDto> listAuthors(){
        return authorService.listAuthors().stream()
                .map(mapper::mapTo)
                .collect(Collectors.toList());
    }

    @PutMapping(path = "/authors/{id}")
    public ResponseEntity<AuthorDto> fullUpdateAuthor(
            @PathVariable("id") Long id,
            @RequestBody AuthorDto authorDto){
        if(!authorService.isExist(id)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        authorDto.setId(id);
        AuthorEntity updatedAuthor = authorService.saveAuthor(mapper.mapFrom(authorDto));
        return new ResponseEntity<>(mapper.mapTo(updatedAuthor), HttpStatus.OK);
    }
    @DeleteMapping(path = "/authors/{id}")
    public void deleteAuthor(@PathVariable("id") Long id){
        authorService.deleteAuthor(id);
    }

    @PatchMapping(path = "/authors/{id}")
    public ResponseEntity<AuthorDto> partialUpdateAuthor(
            @PathVariable("id") Long id,
            @RequestBody AuthorDto authorDto){
        if(!authorService.isExist(id)){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        AuthorEntity updatedAuthor = authorService.partialUpdate(id,mapper.mapFrom(authorDto));
        return new ResponseEntity<>(mapper.mapTo(updatedAuthor), HttpStatus.OK);
    }
}
