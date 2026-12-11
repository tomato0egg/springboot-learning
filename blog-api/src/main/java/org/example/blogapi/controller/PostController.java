package org.example.blogapi.controller;


import org.example.blogapi.model.Post;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PostController {
    private List<Post> posts = new ArrayList<Post>(List.of(
            new Post(1L, "Vue3 入门", "林顿", 320, 45, "前端"),
            new Post(2L, "Java 集合", "林顿", 180, 30, "后端"),
            new Post(3L, "SQL 基础", "林顿", 90, 12, "数据库"),
            new Post(4L, "Stream 实战", "林顿", 260, 58, "后端"),
            new Post(5L, "CSS 布局", "林顿", 70, 8, "前端")
    ));
    @GetMapping("/posts")
    public List<Post> getPosts() {
        return posts;
    }
}
