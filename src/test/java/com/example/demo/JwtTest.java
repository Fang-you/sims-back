package com.example.demo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void testGenerateJwt() {
        // 新版本推荐使用安全的密钥生成方式
        String secretString = "mySecretKeyMySecretKeyMySecretKey"; // 至少32字符
        SecretKey key = Keys.hmacShaKeyFor(secretString.getBytes());

        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("username", "admin");
        dataMap.put("role", "ADMIN");

        String jwt = Jwts.builder()
                .setClaims(dataMap) // 新版本使用 setClaims 而不是 addClaims
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))// 设置过期时间一个小时后过期
                .signWith(key, SignatureAlgorithm.HS256) // 新的签名方式
                .compact();
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiQURNSU4iLCJ1c2VybmFtZSI6ImFkbWluIiwiZXhwIjoxNzU4OTY4NTE4fQ.2pw5wkk_JGXnqBqbNJZGVyjHbLM0dXYu8NXyKVKTVgo";
        // 使用与生成时相同的密钥
        String secretString = "mySecretKeyMySecretKeyMySecretKey";
        SecretKey key = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));
        Claims claims = Jwts.parser()
                .setSigningKey(key)// 设置密钥
                .parseClaimsJws(token)// 解析JWT
                .getBody();// 获取Claims
        System.out.println(claims);
    }

}
