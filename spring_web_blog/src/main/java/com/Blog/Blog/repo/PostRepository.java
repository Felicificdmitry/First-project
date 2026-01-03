package com.Blog.Blog.repo;

import com.Blog.Blog.models.Post;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PostRepository extends CrudRepository<Post, Long>{

}
