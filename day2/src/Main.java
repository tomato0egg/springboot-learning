
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        List<Post> posts = new ArrayList<>();
        posts.add(new Post(1L, "Vue3 入门", "林顿", 320, 45, "前端"));
        posts.add(new Post(2L, "Java 集合", "林顿", 180, 30, "后端"));
        posts.add(new Post(3L, "SQL 基础", "林顿", 90, 12, "数据库"));
        posts.add(new Post(4L, "Stream 实战", "林顿", 260, 58, "后端"));
        posts.add(new Post(5L, "CSS 布局", "林顿", 70, 8, "前端"));

        Predicate<Post> isHot=post -> post.getViews() > 100;//判断浏览量是否大于100
        Function<Post, String> getTitle= post -> post.getTitle();//获取文章标题
        Consumer<Post> print= post -> System.out.println(post.getTitle());//打印文章标题
        Supplier<Post> makePost = ()->new Post(6L,"新文章","林顿",100,10,"前端");

        System.out.println(isHot.test(posts.get(0)));
        System.out.println(getTitle.apply(posts.get(0)));
        print.accept(posts.get(0));
        System.out.println(makePost.get().getTitle());

        List<String> hotTitles = posts.stream().filter(isHot).map(getTitle).collect(Collectors.toList());
        List<Post> hotPosts = posts.stream().sorted((x,y)->y.getViews()- x.getViews()).collect(Collectors.toList());
        int totalLikes = posts.stream().mapToInt(Post::getLikes).sum();
        System.out.println(hotTitles);
        hotPosts.forEach(System.out::println);
        System.out.println(totalLikes);

        try {
            System.out.println(getPostById(posts, 2L));
            System.out.println(getPostById(posts, 99L));
        }catch (Exception e){
            System.out.println("查不到文章：");
            e.printStackTrace();
        }finally {
            System.out.println("查询结束");
        }

    }
    public static Post getPostById(List<Post> post,Long id) {
        for (Post p : post) {
            if (p.getId().equals(id)) {
                return p;
            }
        }

        throw new PostNotFoundException(id);
    }
}