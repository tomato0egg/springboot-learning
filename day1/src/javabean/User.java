package javabean;
public class User {
    private int id;           // 用户编号，整数
    private String username;  // 用户名，字符串
    private String password;  // 密码，字符串
    private String role;      // 角色，字符串，比如 "user" / "admin"

    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}