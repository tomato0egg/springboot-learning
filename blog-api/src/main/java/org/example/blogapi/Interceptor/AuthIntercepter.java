package org.example.blogapi.Interceptor;


import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.blogapi.common.Result;
import org.example.blogapi.util.JwtUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

@Component
public class AuthIntercepter implements HandlerInterceptor {

    private JwtUtil jwtUtil;
    private ObjectMapper objectMapper;
    public AuthIntercepter(JwtUtil jwtUtil, ObjectMapper objectMapper) {
        this.jwtUtil=jwtUtil;
        this.objectMapper=objectMapper;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler) throws Exception {
        if(request.getMethod().equals("OPTIONS")){
            return  true;
        }
        if(request.getMethod().equals("GET")){
            if(request.getRequestURI().startsWith("/posts")){
                    return true;
            }
        }
        String auth = request.getHeader("Authorization");
        if(auth!=null&&auth.startsWith("Bearer ")){
            String username = null;
            try {
                username=jwtUtil.parseUsername(auth.substring(7));
            }catch (JwtException e){
                response.setStatus(401);
                response.setContentType("application/json;charset=utf-8");
                response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401,"未登录")));
                return false;
            }
            request.setAttribute("username",username);
            return  true;
        }else {
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write(objectMapper.writeValueAsString(Result.fail(401,"未登录")));
            return false;
        }
    }

}
