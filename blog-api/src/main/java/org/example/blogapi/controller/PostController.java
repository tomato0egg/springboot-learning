package org.example.blogapi.controller;


import org.example.blogapi.model.Post;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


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
    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@RequestBody Post post) {
        if(post.getTitle()==null||post.getTitle().isBlank()){//post.getTitle().trim().equals("")
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
            //return ResponseEntity.badRequest().build();
        }
        Post post1 = new Post((long) posts.size()+1,post.getTitle(),post.getAuthor(),0,0,post.getCategory());
        posts.add(post1);
        return ResponseEntity.status(HttpStatus.CREATED).body(post1);
    }
    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id,@RequestBody Post post){
        for(Post p:posts){
            if(p.getId().equals(id)){
                if(post.getTitle()==null||post.getTitle().isBlank()){
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
                }
                p.setTitle(post.getTitle());
                p.setAuthor(post.getAuthor());
                p.setCategory(post.getCategory());
                p.setViews(post.getViews());
                p.setLikes(post.getLikes());
                return ResponseEntity.status(HttpStatus.OK).body(p);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id,无法修改"));
    }
    @DeleteMapping("/posts/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id){
        for(Post p:posts){
            if(p.getId().equals(id)){
                posts.remove(p);
                return ResponseEntity.status(HttpStatus.OK).body(Map.of("status",200,"msg","删除成功:id"+id));
            }

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id，无法删除"));
    }
}
