package org.example.blogapi.util;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    public String generateToken(String username,String role){
        String token = Jwts.builder()
                .subject(username)
                .claim("role",role)
                .expiration(new Date(System.currentTimeMillis()+26060*1000))
                .compact();
        return token;
    }
    public String parseUsername(String token){

        return
    }
}
