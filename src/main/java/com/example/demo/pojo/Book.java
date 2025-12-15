package com.example.demo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private LocalDate publishedDate;
    private String coverUrl;
    private Integer quantity;
    private Long createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BorrowRecord {
        private Long id;
        private Long bookId;          // 图书ID
        private Long userId;          // 读者ID
        private LocalDateTime borrowDate;  // 借书时间
        private LocalDateTime returnDate;  // 还书时间
    }
}
