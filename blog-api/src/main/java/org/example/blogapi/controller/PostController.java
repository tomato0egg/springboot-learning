package org.example.blogapi.controller;



import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.blogapi.mapper.PostMapper;
import org.example.blogapi.model.Post;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;


@RestController
public class PostController {
    private final PostMapper postMapper;
    public PostController(PostMapper postMapper) {
        this.postMapper = postMapper;
    }

    @GetMapping("/posts")
    public List<Post> getPosts(@RequestParam(required = false) String category,@RequestParam(required = false) String keyword) {
        Wrapper<Post> wrapper= new LambdaQueryWrapper<Post>()
                .eq(category!=null,Post::getCategory, category)
                .like(keyword!=null,Post::getTitle,keyword)
                .orderByDesc(Post::getId);
        return postMapper.selectList(wrapper);
    }
    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@RequestBody Post post) {
        if(post.getTitle()==null||post.getTitle().isBlank()){//post.getTitle().trim().equals("")
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
            //return ResponseEntity.badRequest().build();
        }
        Post post1 = new Post(null,post.getTitle(),post.getAuthor(),0,0,post.getCategory());
        postMapper.insert(post1);
        return ResponseEntity.status(HttpStatus.CREATED).body(post1);
    }
    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id,@RequestBody Post post){
        Post old = postMapper.selectById(id);
        if(old==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id,无法修改"));
        }
        if(post.getTitle()==null||post.getTitle().isBlank()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("status",400,"msg","标题为空"));
        }

        old.setTitle(post.getTitle());
        old.setAuthor(post.getAuthor());
        old.setCategory(post.getCategory());
        //更新到数据库
        postMapper.updateById(old);//返回int
        return ResponseEntity.status(HttpStatus.OK).body(old);


    }
    @DeleteMapping("/posts/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id){
        if(postMapper.selectById(id)==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("status",404,"msg","未找到对应id，无法删除"));
        }
        postMapper.deleteById(id);//返回int
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("status",200,"msg","删除成功:id"+id));
    }

    @GetMapping("/posts/page")
    public IPage<Post> getPostByPage(@RequestParam(defaultValue = "1")long page,@RequestParam(defaultValue = "2")long size){
        IPage<Post> ipage = new Page<>(page,size);
        Wrapper<Post> wrapper = new LambdaQueryWrapper<Post>()
                .orderByDesc(Post::getId);
        return postMapper.selectPage(ipage,wrapper);
    }
}
