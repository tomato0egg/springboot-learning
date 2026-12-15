package org.example.blogapi.controller;



import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.blogapi.mapper.PostMapper;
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
    public ResponseEntity<?> createPost(@RequestBody Post post) {
        if(post.getTitle()==null||post.getTitle().isBlank()){//post.getTitle().trim().equals("")
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
            //return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPost(post));
    }
    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id,@RequestBody Post post){
        Post result = postService.updatePost(id,post);
        if(result==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id,无法修改"));
        }else {
            if(post.getTitle()==null||post.getTitle().isBlank()){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
            }
            return ResponseEntity.status(HttpStatus.OK).body(result);
        }
    }
    @DeleteMapping("/posts/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id){
        if(!postService.deletePost(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id，无法删除"));
        }

        return ResponseEntity.status(HttpStatus.OK).body(Map.of("status",200,"msg","删除成功:id"+id));
    }

    @GetMapping("/posts/page")
    public IPage<Post> getPostByPage(@RequestParam(defaultValue = "1")long page,@RequestParam(defaultValue = "2")long size){
        return postService.pagePosts(page,size);
    }
}
