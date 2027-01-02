package org.example.blogapi.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;

@TableName("posts")
public class Post {
    @TableId(type = IdType.AUTO) private Long id;
    @NotBlank(message = "标题不能为空") private String title;
    private String author;
    private Integer views;
    private Integer likes;
    private String category;
    @NotBlank(message = "正文不能为空") private String content;

    public Post() {
    }

    public Post(Long id, String title, String author, Integer views, Integer likes, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.views = views;
        this.likes = likes;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getViews() {
        return views;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", views=" + views +
                ", likes=" + likes +
                ", category='" + category + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
