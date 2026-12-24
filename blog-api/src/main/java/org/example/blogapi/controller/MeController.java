package org.example.blogapi.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.blogapi.model.User;
import org.example.blogapi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MeController {
    private UserService userService;
    public MeController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/me")
    public ResponseEntity<?> getMe(HttpServletRequest request){
        User user= userService.getByUsername(request.getAttribute("username").toString());
        if (user!=null){
            return ResponseEntity.status(200).body(Map.of(
                "status",200,
                "id",user.getId(),
                "username",user.getUsername(),
                "nickname",user.getNickname(),
                "role",user.getRole()
            ));
        }else {
            return ResponseEntity.status(400).body(Map.of(
                    "status",400,
                    "msg","该用户不存在"
            ));
        }
    }
}
