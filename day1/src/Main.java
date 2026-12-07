import javabean.BlogPost;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        PostManager.addPost(new BlogPost(1, "Vue3 入门笔记", "前端", "Vue3 组合式 API 入门", 120));
        PostManager.addPost(new BlogPost(2, "SpringBoot 第一个接口", "后端", "用 SpringBoot 写 GET /hello", 98));
        PostManager.addPost(new BlogPost(3, "Java 集合底层解析", "后端", "ArrayList 和 HashMap 底层原理", 150));
        PostManager.addPost(new BlogPost(4, "Pinia 状态管理实战", "前端", "Vue3 里用 Pinia 存文章列表", 86));
        PostManager.addPost(new BlogPost(5, "MySQL 分页查询", "数据库", "用 LIMIT 做分页", 64));

        HashMap<String,BlogPost> blogPostMap = new HashMap<>();
        for (BlogPost blogPost : PostManager.getBlogPosts()) {
            blogPostMap.put(blogPost.getTitle(), blogPost);
        }

        for(BlogPost blogPost: PostManager.getBlogPosts()){
            if(blogPost.getCategory().equals("前端")){
                System.out.println(blogPost);
            }
        }

        System.out.println(PostManager.getBlogPosts().stream().filter(n -> n.getCategory().equals("前端")).collect(Collectors.toList()));
        System.out.println("-------------------------------------");

        PostManager.getBlogPosts().forEach(System.out::println);
        System.out.println("-------------------------------------");

        PostManager.listByCategory("前端").forEach(System.out::println);
        System.out.println("-------------------------------------");

        System.out.println(PostManager.getPostById(2));
        System.out.println("-------------------------------------");

        PostManager.searchByTitle("Vue").forEach(System.out::println);
    }
}