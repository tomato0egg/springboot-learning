//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        PostDao.findAll().forEach(System.out::println);
        System.out.println(PostDao.findById(2L));
        try {
            System.out.println(PostDao.findById(99L));
        }catch (PostNotFoundException e){
            System.out.println("查不到文章："+e.getMessage());
        }finally {
            System.out.println("查询结束");
        }

    }
}