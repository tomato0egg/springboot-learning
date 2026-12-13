package org.example.blogapi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.blogapi.model.Post;

@Mapper
public interface PostMapper extends BaseMapper<Post> {
}
