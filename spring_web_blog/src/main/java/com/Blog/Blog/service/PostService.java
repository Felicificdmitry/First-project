package com.Blog.Blog.service;


import com.Blog.Blog.models.Post;
import com.Blog.Blog.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class PostService {

    @Autowired
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Iterable<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // Альтернативный вариант - принимает готовый объект Post
    public Post savePost(Post post) {
        return postRepository.save(post);
    }

    public Optional<Post> findById (long id){
        return postRepository.findById(id);
    }

    public Post incrementViews(Post Post) {
        Post.setViews(Post.getViews() + 1);
        return Post;
    }
    public void deletePost(Post post) {
        postRepository.delete(post);
    }

    public List<Post> findTodayPosts(){
        LocalDate today = LocalDate.now();
        Iterable<Post> posts = postRepository.findAll();
        List<Post> todayPosts = new ArrayList<>();

        //Через объект пост перебираем массив постов, сравниваем время и передаем дальше
        for (Post post : posts) {
            if (post.getRegistrationDate() != null &&
                    post.getRegistrationDate().equals(today)) {
                todayPosts.add(post);
            }
        }
      return todayPosts;
    }

    public List<Post> findPopularPosts() {
        //достаем из базы посты и делаем массив
        Iterable<Post> posts = postRepository.findAll();
        //Создаем пустой массив из объектов постов
        List<Post> popularPosts = new ArrayList<>();

        for (Post post : posts) {
            if (post.getViews() != 0 && post.getViews() >= 10) {
                popularPosts.add(post);
            }
        }

        for (int i = 0; i < popularPosts.size() - 1; i++) {
            for (int j = i + 1; j < popularPosts.size(); j++) {
                if (popularPosts.get(i).getViews() < popularPosts.get(j).getViews()) {
                    // Меняем местами
                    Post temp = popularPosts.get(i);
                    popularPosts.set(i, popularPosts.get(j));
                    popularPosts.set(j, temp);
                }
            }
        }
        return popularPosts;
    }





}



