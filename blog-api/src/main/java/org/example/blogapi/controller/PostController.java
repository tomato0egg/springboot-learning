package org.example.blogapi.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.blogapi.common.GlobalExceptionHandler;
import org.example.blogapi.common.Result;
import org.example.blogapi.model.Post;
import org.example.blogapi.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;


@RestController
public class PostController {
    private final PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }
    //获取文章列表
    @GetMapping("/posts")
    public ResponseEntity<?> getPosts(@RequestParam(required = false) String category,@RequestParam(required = false) String keyword) {
        return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"获取成功",postService.listPosts(category,keyword)));
    }
    //创建文章
    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@Valid @RequestBody Post post, HttpServletRequest request) {
        post.setAuthor(request.getAttribute("username").toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(Result.ok(201,"成功",postService.createPost(post)));
    }
    //修改文章
    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id, @Valid @RequestBody Post post, HttpServletRequest request) {
        Post oldPost = postService.getPostById(id);
        if(oldPost!=null){
            if(!request.getAttribute("username").toString().equals(oldPost.getAuthor())){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Result.fail(403,"非作者本人禁止修改"));
            }
            Post newPost = postService.updatePost(id,post);
            if(newPost!=null){
                return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"成功",newPost));
            }else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.fail(404,"修改失败"));
            }
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.fail(404,"未找到对应id,无法修改"));
        }


    }
    //删除文章
    @DeleteMapping("/posts/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id,HttpServletRequest request) {
        Post oldPost = postService.getPostById(id);
        if(oldPost!=null){
            if(!request.getAttribute("username").toString().equals(oldPost.getAuthor())){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Result.fail(403,"非作者本人禁止删除"));
            }
            if(postService.deletePost(id)){
                return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"删除成功:id",id));
            }else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.fail(404,"删除失败"));
            }
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.fail(404,"未找到对应id，无法删除"));
        }

    }
    //获取文章页
    @GetMapping("/posts/page")
    public ResponseEntity<?> getPostByPage(@RequestParam(defaultValue = "1")long page,@RequestParam(defaultValue = "2")long size){
        return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"分页成功",postService.pagePosts(page,size)));
    }
    //根据id查询文章
    @GetMapping("/posts/{id}")
    public ResponseEntity<?> getPost(@PathVariable Long id){
        Post post = postService.getPostById(id);
        if(post!=null){
            return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"成功",post));
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.fail(404,"文章不存在"));
        }
    }
}
