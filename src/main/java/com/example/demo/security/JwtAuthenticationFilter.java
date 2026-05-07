//package com.example.demo.security;
//
//import com.example.demo.mapper.UserMapper;
//// ！！！这里改成你项目真实路径：model.entity 不是 entity！！！
//import com.example.demo.model.entity.User;
//// ！！！补上LambdaQueryWrapper导入！！！
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import io.jsonwebtoken.JwtException;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Collections;
//
//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @Autowired
//    private UserMapper userMapper;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain) throws ServletException, IOException {
//        // 1. 从请求头中获取Authorization字段
//        String authHeader = request.getHeader("Authorization");
//
//        // 2. 判断是否存在有效的Bearer Token（格式：Bearer 令牌）
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        // 3. 截取真正的JWT字符串（去掉Bearer前缀）
//        String jwt = authHeader.substring(7);
//
//        try {
//            // 4. 解析JWT，提取用户名
//            String username = jwtUtil.extractUsername(jwt);
//
//            // 5. 校验用户名不为空，且Security上下文中无认证信息
//            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//                // 6. 校验用户是否存在
//                LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
//                wrapper.eq(User::getUsername, username);
//                User user = userMapper.selectOne(wrapper);
//
//                if (user == null) {
//                    filterChain.doFilter(request, response);
//                    return;
//                }
//
//                // 7. 构建UserDetails对象
//                UserDetails userDetails = new org.springframework.security.core.userdetails.User(
//                        user.getUsername(),
//                        user.getPassword(),
//                        Collections.emptyList()
//                );
//
//                // 8. 构建认证令牌
//                UsernamePasswordAuthenticationToken authenticationToken =
//                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//
//                // 9. 存入Security上下文
//                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//            }
//        } catch (JwtException e) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        filterChain.doFilter(request, response);
//    }
//}


package com.example.demo.security;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.entity.User;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserMapper userMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // ===================== 🔥 核心修复：直接放行 /api/chat =====================
        String requestUri = request.getRequestURI();
        if ("/api/chat".equals(requestUri)) {
            filterChain.doFilter(request, response);
            return;
        }
        // =======================================================================

        // 1. 从请求头中获取Authorization字段
        String authHeader = request.getHeader("Authorization");

        // 2. 判断是否存在有效的Bearer Token（格式：Bearer 令牌）
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 截取真正的JWT字符串（去掉Bearer前缀）
        String jwt = authHeader.substring(7);

        try {
            // 4. 解析JWT，提取用户名
            String username = jwtUtil.extractUsername(jwt);

            // 5. 校验用户名不为空，且Security上下文中无认证信息
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 6. 校验用户是否存在
                LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(User::getUsername, username);
                User user = userMapper.selectOne(wrapper);

                if (user == null) {
                    filterChain.doFilter(request, response);
                    return;
                }

                // 7. 构建UserDetails对象
                UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        Collections.emptyList()
                );

                // 8. 构建认证令牌
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // 9. 存入Security上下文
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        } catch (JwtException e) {
            filterChain.doFilter(request, response);
            return;
        }

        filterChain.doFilter(request, response);
    }
}