package org.example.blogapi.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import net.sf.jsqlparser.expression.operators.relational.Matches;
import net.sf.jsqlparser.statement.select.Select;
import org.example.blogapi.mapper.UserMapper;
import org.example.blogapi.model.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserMapper userMapper;

    public UserService(UserMapper userMapper){
        this.userMapper =  userMapper;
    }

    public User register(User user){
        if(user.getUsername()==null||user.getUsername().isBlank()||user.getPassword()==null||user.getPassword().isBlank()){
            throw new IllegalArgumentException("用户名和密码不能为空");
        }
        Wrapper<User> wrapper = new LambdaQueryWrapper<User>()
                .eq(User::getUsername,user.getUsername());
        if(userMapper.selectOne(wrapper)!=null){
               throw new IllegalArgumentException("用户名已存在");
        }
        if(user.getNickname()==null){
            user.setNickname(user.getUsername());
        }
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        userMapper.insert(user);
        return user;
    }

    public User login(String username,String password){
        Wrapper<User> wrapper = new LambdaQueryWrapper<User>()
                .eq(User::getUsername,username);
        User user = userMapper.selectOne(wrapper);
        String username_mysql = user.getUsername();
        String password_mysql = user.getPassword();
        if(username==null||password==null||username.isBlank()||password.isBlank()){
            throw new IllegalArgumentException("用户名和密码不能为空");
        }
        if (userMapper.selectOne(wrapper)==null||!new BCryptPasswordEncoder().matches(password,password_mysql)){
            throw new IllegalArgumentException("用户名或者密码错误");
        }

        return user;
    }

}
