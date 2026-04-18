package com.example.demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");

        if (token == null || !token.startsWith("Bearer ")) {
            // 设置响应编码为 UTF-8
            response.setContentType("text/html;charset=UTF-8");
            response.setStatus(401);
            response.getWriter().write("未授权，请先登录");
            return false;
        }
        return true;
    }
}