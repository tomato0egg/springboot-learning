import javabean.BlogPost;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class PostManager {

    public static void addPost(BlogPost blogPost) {
        Post.blogPosts.add(blogPost);
    }
    public static BlogPost getPostId(int id){
        for (BlogPost blogPost : Post.blogPosts) {
            if (blogPost.getId() == id) {
                return blogPost;
            }
        }
        return  null;
    }
    public static ArrayList<BlogPost> listCategory(String category){
        return (ArrayList<BlogPost>) Post.blogPosts.stream().filter(n -> n.getCategory().equals(category)).collect(Collectors.toList());
    }
    public static ArrayList<BlogPost> searchByTitle(String number){
        return (ArrayList<BlogPost>) Post.blogPosts.stream().filter(n -> n.getTitle().contains(number)).collect(Collectors.toList());
    }
}
