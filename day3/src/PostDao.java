import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class PostDao {
    public static List<Post> findAll(){
        Connection conn = DbUtil.getConnection();
        List<Post> posts = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT id, title, author, views, likes, category FROM posts ORDER BY id");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                posts.add(
                        new Post(rs.getLong("id"),rs.getString("title"),rs.getString("author"),rs.getInt("views"),rs.getInt("likes"),rs.getString("category"))
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  posts;
    }

    public static Post findById(Long id){
        Connection conn = DbUtil.getConnection();
        try{
            PreparedStatement ps = conn.prepareStatement("SELECT id, title, author, views, likes, category FROM posts WHERE id = ?");
            ps.setLong(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Post(rs.getLong("id"),rs.getString("title"),rs.getString("author"),rs.getInt("views"),rs.getInt("likes"),rs.getString("category"));
            }

        }catch (Exception e){
            throw new RuntimeException(e);
        }
        throw new PostNotFoundException(id);
    }
}
