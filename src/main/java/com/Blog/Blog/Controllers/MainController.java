package com.Blog.Blog.Controllers;

import com.Blog.Blog.models.Post;
import com.Blog.Blog.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {


    @Autowired
    private PostRepository postRepository;

    @GetMapping("/")
    public String home( Model model) {
        Iterable<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "home";
    }
    @GetMapping("/about")
    public String about( Model model) {
        return "about";
    }


    @Controller
    public class LoginController {

        @GetMapping("/login")
        public String login() {
            return "login"; // Возвращает login.html
        }
    }

}