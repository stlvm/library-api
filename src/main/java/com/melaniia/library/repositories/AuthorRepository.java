package com.melaniia.library.repositories;

import com.melaniia.library.domain.entities.AuthorEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends CrudRepository<AuthorEntity, Long>{
    Iterable<AuthorEntity> ageLessThan(Integer age);

    @Query("SELECT a FROM AuthorEntity a where age > ?1")
    Iterable<AuthorEntity> findAuthorsWithAgeHigherThan(int i);
}
