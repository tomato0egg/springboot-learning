package org.example.blogapi.Interceptor;


import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.blogapi.util.JwtUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthIntercepter implements HandlerInterceptor {

    private JwtUtil jwtUtil;
    public AuthIntercepter(JwtUtil jwtUtil) {
        this.jwtUtil=jwtUtil;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler) throws Exception {
        String auth = request.getHeader("Authorization");
        if(auth!=null&&auth.startsWith("Bearer ")){
            String username = null;
            try {
                username=jwtUtil.parseUsername(auth.substring(7));
            }catch (JwtException e){
                response.setStatus(401);
                response.setContentType("application/json;charset=utf-8");
                response.getWriter().write("{\"status\":401,\"msg\":\"未登录\"}");
                return false;
            }
            request.setAttribute("username",username);
            return  true;
        }else {
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"status\":401,\"msg\":\"未登录\"}");
            return false;
        }
    }

}
