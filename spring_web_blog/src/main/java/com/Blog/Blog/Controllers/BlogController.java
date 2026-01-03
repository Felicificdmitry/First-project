package com.Blog.Blog.Controllers;

import com.Blog.Blog.models.Post;
import com.Blog.Blog.repo.PostRepository;
import com.Blog.Blog.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Controller
public class BlogController {

    @Autowired // добовляем репозиторий, как манипулятор с функциями
    private PostRepository postRepository;

    @Autowired  // добовляем прослойку сервиса для функций
    private PostService postService;



//реализация с прослойкой сервиса
    @GetMapping("/blog")
    public String blogMain(Model model) {
        Iterable<Post> posts = postService.getAllPosts();
        model.addAttribute("posts", posts);

        return "blog-main";
    }

    @GetMapping("/blog/add")
    public String blogAdd(Model model) {
        return "blog-add";
    }

    @PostMapping("/blog/add")
    public String blogPostAdd(@RequestParam String title, @RequestParam String anons, @RequestParam String full_text, Model model) {
        Post post = new Post(title, anons, full_text);
        postService.savePost(post);
        return "redirect:/blog";
    }

    @GetMapping("/blog/{id}")
    public String blogDetails(@PathVariable(value = "id") long id, Model model) {
        Optional<Post> postOptional = postService.findById(id);
        // Если пост не найден - делаем редирект
        if (postOptional.isEmpty()) { // или !postOptional.isPresent()
            return "redirect:/blog";
        }
        // Достаем пост из Optional (мы уверены, что он там есть)
        Post post = postOptional.get();

        //считаем просмотры
        postService.incrementViews(post);
        postService.savePost(post);

        model.addAttribute("post", post);
        return "blog-details";
    }

    @GetMapping("/blog/{id}/edit")
    public String blogEdit(@PathVariable(value = "id") long id, Model model) {
            // Используем тот же Optional для проверки и получения данных
            Optional<Post> postOptional = postService.findById(id);

            // Достаем пост из Optional (мы уверены, что он там есть)
            Post post = postOptional.get();

            // Передаем в модель сам объект Post, а не список
            model.addAttribute("post", post);
        return "blog-edit";
    }

    @PostMapping("/blog/{id}/edit")
    public String blogEdit(@PathVariable(value = "id") long id, @RequestParam String title, @RequestParam String anons, @RequestParam String full_text, Model model) {
        Post post = postService.findById(id).orElseThrow();
        post.setTitle(title);
        post.setAnons(anons);
        post.setFull_text(full_text);
        postService.savePost(post);
        return "redirect:/blog";
    }

    @PostMapping("/blog/{id}/remove")
    public String blogDelete(@PathVariable(value = "id") long id, Model model) {
        Post post = postService.findById(id).orElseThrow();
        postService.deletePost(post);
        return "redirect:/blog";
    }

    @GetMapping("/blog/today")
    public String blogToday( Model model) {
        //Через объект пост перебираем массив постов, сравниваем время и передаем дальше
        model.addAttribute("posts", postService.findTodayPosts());
        return "blog-today";
    }

    @GetMapping("/blog/popular")
    public String blogPopular( Model model) {
        model.addAttribute("posts", postService.findPopularPosts());
        return "popular";
    }










}
