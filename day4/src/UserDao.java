import java.nio.file.attribute.AclEntryPermission;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    public static List<User> findAll(){
        Connection conn = DbUtil.getConnection();
        String sql = "SELECT * FROM USERS";
        List<User> userList = new ArrayList<>();
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                userList.add(
                        new User(rs.getLong("id"), rs.getString("username"),rs.getString("password"),rs.getString("role"))
                );
            }

        }catch (SQLException e){
            throw  new RuntimeException(e);
        }
        return userList;
    }

    public static User findById(Long id){
        Connection conn = DbUtil.getConnection();
        String sql = "SELECT * FROM USERS WHERE id = ?";
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new User(rs.getLong("id"), rs.getString("username"),rs.getString("password"),rs.getString("role"));
            }
        }catch (SQLException e){
            throw  new RuntimeException(e);
        }
        throw new  UserNotFoundException(id);
    }

    public static User findByUsername(String username){
        Connection conn = DbUtil.getConnection();
        String sql = "SELECT * FROM USERS WHERE username = ?";
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new User(rs.getLong("id"), rs.getString("username"),rs.getString("password"),rs.getString("role"));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        throw  new  UserNotFoundException(username);
    }
}
