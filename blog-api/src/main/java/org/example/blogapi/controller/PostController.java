package org.example.blogapi.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.servlet.http.HttpServletRequest;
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
    @GetMapping("/posts")
    public List<Post> getPosts(@RequestParam(required = false) String category,@RequestParam(required = false) String keyword) {
        return postService.listPosts(category,keyword);
    }
    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@RequestBody Post post, HttpServletRequest request) {
        post.setAuthor(request.getAttribute("username").toString());
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(Result.ok(201,"成功",postService.createPost(post)));
        }catch (IllegalArgumentException e){
            return GlobalExceptionHandler.handleIllegalArgument(e);
        }
    }
    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id,@RequestBody Post post,HttpServletRequest request) {

        try{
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
        }catch (IllegalArgumentException e){
            return GlobalExceptionHandler.handleIllegalArgument(e);
        }

    }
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

    @GetMapping("/posts/page")
    public IPage<Post> getPostByPage(@RequestParam(defaultValue = "1")long page,@RequestParam(defaultValue = "2")long size){
        return postService.pagePosts(page,size);
    }
}
