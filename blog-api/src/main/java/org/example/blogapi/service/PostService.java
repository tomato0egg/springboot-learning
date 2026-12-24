package org.example.blogapi.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import net.sf.jsqlparser.statement.select.Select;
import org.example.blogapi.mapper.PostMapper;
import org.example.blogapi.model.Post;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Service
public class PostService {
    private PostMapper postMapper;

    public PostService(PostMapper postMapper) {
        this.postMapper = postMapper;

    }
    public List<Post> listPosts(String category,String keyword){
        Wrapper<Post> wrapper = new LambdaQueryWrapper<Post>()
                .eq(category != null&&!category.isBlank(),Post::getCategory,category)
                .like(keyword!=null&&!keyword.isBlank(),Post::getTitle,keyword)
                .orderByDesc(Post::getId);

        return postMapper.selectList(wrapper);
    }
    public IPage<Post> pagePosts(long page,long size){
        IPage<Post> ipage = new Page<>(page,size);
        Wrapper<Post> wrapper = new LambdaQueryWrapper<Post>()
                .orderByDesc(Post::getId);
        return postMapper.selectPage(ipage,wrapper);
    }
    public Post createPost(Post post){
        if(post.getTitle()==null||post.getTitle().isBlank()){//post.getTitle().trim().equals("")
            throw new IllegalArgumentException("标题不能为空");
        }
        post.setLikes(0);
        post.setViews(0);
        postMapper.insert(post);
        return post;
    }
    public Post updatePost(Long id,Post post){
        if(post.getTitle()==null||post.getTitle().isBlank()){//post.getTitle().trim().equals("")
            throw new IllegalArgumentException("标题不能为空");
        }
        post.setId(id);

        if(postMapper.selectById(id)==null){
            return null;
        }
        if(postMapper.updateById(post)>0){
            return postMapper.selectById(id);
        }else {
            return null;
        }
    }
    public boolean deletePost(Long id){
        return postMapper.deleteById(id)>0;
    }
    public Post  getPostById(Long id){
        return postMapper.selectById(id);
    }
}
