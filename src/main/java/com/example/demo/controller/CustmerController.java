package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class CustmerController {

    @Autowired
    private RestTemplate restTemplate;

    private static final String DEEPSEEK_URL =
            "http://localhost:3001/api/v1/workspace/mychat2/thread/55378982-8248-4c12-91d2-772da90e95de/chat";

    private static final String TOKEN = "Bearer E0Q42ZR-X1JMS82-NYWQD4Y-F2XZB0T"; // ✅ 这里换成你的真实TOKEN

    @PostMapping("/chat")
    public ResponseEntity<?> chat(@RequestBody Map<String, Object> req) {

        // 1. 接收前端消息
        String message = (String) req.get("message");

        // 2. 构造转发给 DeepSeek 的 body
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("message", message);
        requestBody.put("mode", "chat"); // ✅ 你说默认 chat
        requestBody.put("userId", 1); // ✅ 你确认了固定为 1

        // 3. 设置 Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", TOKEN);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // 4. 发请求
        String aiResponse = restTemplate.postForObject(DEEPSEEK_URL, entity, String.class);

        // 5. 返回给前端
        return ResponseEntity.ok(aiResponse);
    }
}
