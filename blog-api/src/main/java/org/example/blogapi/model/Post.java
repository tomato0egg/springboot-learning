package org.example.blogapi.model;

public class Post {
    private Long id;
    private String title;
    private String author;
    private int views;
    private int likes;
    private String category;

    public Post() {
    }

    public Post(Long id, String title, String author, int views, int likes, String category) {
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

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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
                '}';
    }
}
