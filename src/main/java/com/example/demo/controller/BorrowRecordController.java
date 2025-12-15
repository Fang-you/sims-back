package com.example.demo.controller;

import com.example.demo.pojo.BorrowRecord;
import com.example.demo.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow-records")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    // 创建借阅请求的DTO类
    public static class BorrowRequest {
        private Long bookId;
        private Long userId;

        // getter和setter方法
        public Long getBookId() {
            return bookId;
        }

        public void setBookId(Long bookId) {
            this.bookId = bookId;
        }

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }
    }

    /**
     * 借阅图书 - 修改为JSON参数
     */
    @PostMapping
    public ResponseEntity<?> borrowBook(@RequestBody BorrowRequest borrowRequest) {
        try {
            Long recordId = borrowRecordService.borrowBook(borrowRequest.getBookId(), borrowRequest.getUserId());
            return ResponseEntity.ok("借阅成功，借阅记录ID: " + recordId);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 归还图书
     */
    @PutMapping("/{id}/return")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        try {
            boolean result = borrowRecordService.returnBook(id);
            if (result) {
                return ResponseEntity.ok("图书归还成功");
            } else {
                return ResponseEntity.badRequest().body("图书归还失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 根据ID获取借阅记录
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getBorrowRecordById(@PathVariable Long id) {
        try {
            BorrowRecord record = borrowRecordService.getBorrowRecordById(id);
            if (record != null) {
                return ResponseEntity.ok(record);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 获取所有借阅记录
     */
    @GetMapping
    public ResponseEntity<?> getAllBorrowRecords() {
        try {
            List<BorrowRecord> records = borrowRecordService.getAllBorrowRecords();
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 根据用户ID获取借阅记录
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getBorrowRecordsByUserId(@PathVariable Long userId) {
        try {
            List<BorrowRecord> records = borrowRecordService.getBorrowRecordsByUserId(userId);
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 根据图书ID获取借阅记录
     */
    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getBorrowRecordsByBookId(@PathVariable Long bookId) {
        try {
            List<BorrowRecord> records = borrowRecordService.getBorrowRecordsByBookId(bookId);
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 获取用户当前借阅中的记录
     */
    @GetMapping("/user/{userId}/borrowing")
    public ResponseEntity<?> getBorrowingRecordsByUserId(@PathVariable Long userId) {
        try {
            List<BorrowRecord> records = borrowRecordService.getBorrowingRecordsByUserId(userId);
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 获取用户当前借阅数量
     */
    @GetMapping("/user/{userId}/borrowing-count")
    public ResponseEntity<?> getBorrowingCountByUserId(@PathVariable Long userId) {
        try {
            int count = borrowRecordService.getBorrowingCountByUserId(userId);
            return ResponseEntity.ok("当前借阅数量: " + count);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 删除借阅记录
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBorrowRecord(@PathVariable Long id) {
        try {
            boolean result = borrowRecordService.deleteBorrowRecord(id);
            if (result) {
                return ResponseEntity.ok("借阅记录删除成功");
            } else {
                return ResponseEntity.badRequest().body("借阅记录删除失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 批量归还图书（扩展功能）
     */
    @PostMapping("/batch-return")
    public ResponseEntity<?> batchReturnBooks(@RequestBody List<Long> recordIds) {
        try {
            int successCount = 0;
            for (Long recordId : recordIds) {
                try {
                    if (borrowRecordService.returnBook(recordId)) {
                        successCount++;
                    }
                } catch (Exception e) {
                    // 单个记录归还失败，继续处理其他记录
                }
            }
            return ResponseEntity.ok("成功归还 " + successCount + " 本图书，共 " + recordIds.size() + " 本");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("批量归还失败: " + e.getMessage());
        }
    }
}