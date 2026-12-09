import java.sql.Connection;
import java.sql.ResultSet;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        UserDao.findAll().forEach(System.out::println);
        System.out.println(UserDao.findById(2L));
        try{
            UserDao.findById(99L);
        }catch (Exception e){
            System.out.println("错误信息："+e.getMessage());
        }
        System.out.println(UserDao.findByUsername("linton"));
        try {
            UserDao.findByUsername("admin");
        }catch (Exception e){
            System.out.println("错误信息："+e.getMessage());
        }
    }
}