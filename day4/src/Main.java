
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