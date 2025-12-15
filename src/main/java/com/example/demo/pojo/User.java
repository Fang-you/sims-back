package com.example.demo.pojo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
        private Long id;
        private String username;
        private String password;
        private String role;          // 存储 "ADMIN" 或 "READER"
        private String nickname;
        private String avatarUrl;
        private String email;
        private String phone;
        private Integer status;       // 0正常，1禁用
        private LocalDateTime lastLoginTime;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
}
