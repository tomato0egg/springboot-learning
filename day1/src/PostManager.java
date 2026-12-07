import javabean.BlogPost;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PostManager {
    private static ArrayList<BlogPost> blogPosts = new ArrayList<>();
    public static ArrayList<BlogPost> getBlogPosts() {
        return blogPosts;
    }
    public static void addPost(BlogPost blogPost) {
        blogPosts.add(blogPost);
    }
    public static BlogPost getPostById(int id){
        for (BlogPost blogPost : blogPosts) {
            if (blogPost.getId() == id) {
                return blogPost;
            }
        }
        return  null;
    }
    public static List<BlogPost> listByCategory(String category){
        return (List<BlogPost>) blogPosts.stream().filter(n -> n.getCategory().equals(category)).collect(Collectors.toList());
    }
    public static List<BlogPost> searchByTitle(String number){
        return (List<BlogPost>) blogPosts.stream().filter(n -> n.getTitle().contains(number)).collect(Collectors.toList());
    }
}
