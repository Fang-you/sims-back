package com.example.demo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecord {
    private Long id;
    private Long bookId;          // 图书ID
    private Long userId;          // 读者ID
    private LocalDateTime borrowDate;  // 借书时间
    private LocalDateTime returnDate;  // 还书时间
}