package org.example.blogapi.controller;

import org.example.blogapi.common.GlobalExceptionHandler;
import org.example.blogapi.common.Result;
import org.example.blogapi.model.User;
import org.example.blogapi.service.UserService;
import org.example.blogapi.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {
    private UserService userService;
    private JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("auth/register")
    public ResponseEntity<?> registerUser(@RequestBody User user){
        User usr = null;
        try {
            usr= userService.register(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(Result.ok(201,"成功",Map.of(
                    "id",usr.getId(),
                    "username",usr.getUsername(),
                    "nickname",usr.getNickname(),
                    "role",usr.getRole(),
                    "token",jwtUtil.generateToken(user.getUsername(),usr.getRole())
            )));
        }catch (IllegalArgumentException e){
            return GlobalExceptionHandler.handleIllegalArgument(e);
        }
    }
    @PostMapping("auth/login")
    public ResponseEntity<?> login(@RequestBody User user){
        try {
            User usr = userService.login(user.getUsername(),user.getPassword());
            return ResponseEntity.status(HttpStatus.OK).body(Result.ok(200,"成功",Map.of(
                    "status",200,
                    "id",usr.getId(),
                    "username",usr.getUsername(),
                    "nickname",usr.getNickname(),
                    "role",usr.getRole(),
                    "token",jwtUtil.generateToken(user.getUsername(),usr.getRole())
            )));
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("status",401,"msg",e.getMessage()));

        }
    }
}
