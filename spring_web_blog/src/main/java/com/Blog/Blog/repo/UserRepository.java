package com.Blog.Blog.repo;

import com.Blog.Blog.models.Person;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<Person, Long> {
}
