package com.Blog.Blog.Controllers;

import com.Blog.Blog.models.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.management.relation.Role;

@Controller
public class LoginController {

        @GetMapping("/registration")
        public String Registration() {
            return "registration"; // Возвращает
        }



    @PostMapping("/registration")
    public void createUserAccount(@RequestParam String name, @RequestParam String password) {

    }
}
