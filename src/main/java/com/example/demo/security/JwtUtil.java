//package com.example.demo.security;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    // 从YAML注入签名密钥
//    @Value("${spring.security.jwt.secret}")
//    private String secret;
//
//    // 从YAML注入过期时间（毫秒）
//    @Value("${spring.security.jwt.expiration-millis}")
//    private long expirationMillis;
//
//    /**
//     * 根据配置的secret生成签名密钥（私钥）
//     */
//    private SecretKey getSignKey() {
//        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//    }
//
//    /**
//     * 生成JWT令牌
//     * @param username 用户名（作为JWT的主题）
//     * @return 生成的JWT字符串
//     */
//    public String generateToken(String username) {
//        Date now = new Date();
//        Date expireDate = new Date(now.getTime() + expirationMillis);
//
//        return Jwts.builder()
//                .subject(username) // 存储用户名
//                .issuedAt(now)     // 签发时间
//                .expiration(expireDate) // 过期时间
//                .signWith(getSignKey()) // 签名（使用密钥）
//                .compact();
//    }
//
//    /**
//     * 解析JWT，获取其中的Claims（包含用户名、过期时间等信息）
//     * @param token JWT字符串
//     * @return 解析后的Claims对象
//     */
//    public Claims extractClaims(String token) {
//        return Jwts.parser()
//                .verifyWith(getSignKey()) // 校验签名（使用同一密钥）
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    /**
//     * 从JWT中提取用户名
//     * @param token JWT字符串
//     * @return 用户名
//     */
//    public String extractUsername(String token) {
//        return extractClaims(token).getSubject();
//    }
//
//    /**
//     * 判断JWT是否过期
//     * @param token JWT字符串
//     * @return true=过期，false=未过期
//     */
//    public boolean isTokenExpired(String token) {
//        return extractClaims(token).getExpiration().before(new Date());
//    }
//}


package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${spring.security.jwt.secret}")
    private String secret;

    @Value("${spring.security.jwt.expiration-millis}")
    private long expirationMillis;

    /**
     * 生成签名密钥
     */
    private SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成JWT令牌（新版API写法，无废弃警告）
     */
    public String generateToken(String username) {
        Date now = new Date();
        Date expireDate = new Date(now.getTime() + expirationMillis);

        return Jwts.builder()
                .subject(username)       // 新版：替代废弃setSubject
                .issuedAt(now)          // 新版：替代废弃setIssuedAt
                .expiration(expireDate) // 新版：替代废弃setExpiration
                .signWith(getSignKey())
                .compact();
    }

    /**
     * 解析JWT获取Claims（新版API，无parserBuilder红错）
     */
    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * 从JWT提取用户名
     */
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    /**
     * 判断Token是否过期
     */
    public boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}