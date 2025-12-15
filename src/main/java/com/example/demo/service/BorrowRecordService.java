package com.example.demo.service;

import com.example.demo.pojo.BorrowRecord;
import java.util.List;

public interface BorrowRecordService {

    /**
     * 借阅图书
     */
    Long borrowBook(Long bookId, Long userId);

    /**
     * 归还图书
     */
    boolean returnBook(Long recordId);

    /**
     * 根据ID查询借阅记录
     */
    BorrowRecord getBorrowRecordById(Long id);

    /**
     * 根据用户ID查询借阅记录
     */
    List<BorrowRecord> getBorrowRecordsByUserId(Long userId);

    /**
     * 根据图书ID查询借阅记录
     */
    List<BorrowRecord> getBorrowRecordsByBookId(Long bookId);

    /**
     * 查询用户当前借阅中的图书数量
     */
    int getBorrowingCountByUserId(Long userId);

    /**
     * 查询用户当前借阅中的记录
     */
    List<BorrowRecord> getBorrowingRecordsByUserId(Long userId);

    /**
     * 删除借阅记录
     */
    boolean deleteBorrowRecord(Long id);

    /**
     * 获取所有借阅记录
     */
    List<BorrowRecord> getAllBorrowRecords();
}