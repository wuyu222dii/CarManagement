package com.wfit.carmanagement.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    // 秘钥（必须安全存储，不要硬编码到代码中）
    private static final String SECRET_KEY = "your-256-bit-secret-your-256-bit-secret";

    // 生成秘钥对象
    private static final Key KEY = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // 默认的 Token 过期时间（单位：毫秒，设置为 1 小时）
    private static final long EXPIRATION_TIME = 3600000;

    /**
     * 生成 JWT Token
     *
     * @param claims 自定义的声明数据
     * @return 生成的 Token
     */
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims) // 自定义声明
                .setIssuedAt(new Date()) // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // 过期时间
                .signWith(KEY, SignatureAlgorithm.HS256) // 签名算法
                .compact();
    }

    /**
     * 解析 JWT Token
     *
     * @param token JWT Token
     * @return 解析后的声明数据
     */
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 验证 Token 是否有效
     *
     * @param token JWT Token
     * @return 是否有效
     */
    public static boolean isTokenValid(String token) {
        try {
            parseToken(token);
            return true;
        } catch (JwtException e) {
            // 捕获所有解析异常，例如过期、篡改等
            return false;
        }
    }

    /**
     * 从 Token 中获取特定的字段
     *
     * @param token JWT Token
     * @param key   字段名
     * @return 字段值
     */
    public static Object getClaim(String token, String key) {
        Claims claims = parseToken(token);
        return claims.get(key);
    }
}
