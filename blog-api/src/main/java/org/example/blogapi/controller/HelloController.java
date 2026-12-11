package org.example.blogapi.controller;

import org.example.blogapi.model.Post;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return new Post(1L,"Vue3 入门","林顿",320,45,"前端").toString();
    }
}
