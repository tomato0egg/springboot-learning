package javabean;

public class BlogPost {
    private int id;            // 文章编号，整数
    private String title;      // 标题，字符串
    private String category;   // 分类，字符串，比如“前端”“后端”
    private String content;    // 内容，字符串
    private int likes;         // 点赞数，整数

    public BlogPost(int id, String title, String category, String content, int likes) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.content = content;
        this.likes = likes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getLikes() { return likes; }
    public void setLikes(int likes) { this.likes = likes; }

    @Override
    public String toString() {
        return "BlogPost{id=" + id + ", title='" + title + "', category='" + category + "', likes=" + likes + "}";
    }
}