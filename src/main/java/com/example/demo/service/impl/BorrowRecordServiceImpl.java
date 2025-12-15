package com.example.demo.service.impl;

import com.example.demo.mapper.BookMapper;
import com.example.demo.mapper.BorrowRecordMapper;
import com.example.demo.mapper.UserMapper;
import com.example.demo.pojo.Book;
import com.example.demo.pojo.BorrowRecord;
import com.example.demo.pojo.User;
import com.example.demo.service.BorrowRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowRecordServiceImpl implements BorrowRecordService {

    @Autowired
    private BorrowRecordMapper borrowRecordMapper;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional
    public Long borrowBook(Long bookId, Long userId) {
        // 1. 验证图书是否存在且有库存
        Book book = bookMapper.getBookById(bookId);
        if (book == null) {
            throw new RuntimeException("图书不存在");
        }
        if (book.getQuantity() <= 0) {
            throw new RuntimeException("图书库存不足");
        }

        // 2. 验证用户是否存在
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 3. 检查用户是否已达到借阅上限（可选）
        int borrowingCount = borrowRecordMapper.countBorrowingByUserId(userId);
        // 假设最大借阅量为5本
        if (borrowingCount >= 5) {
            throw new RuntimeException("已达到最大借阅数量");
        }

        // 4. 创建借阅记录
        BorrowRecord record = new BorrowRecord();
        record.setBookId(bookId);
        record.setUserId(userId);
        record.setBorrowDate(LocalDateTime.now());

        int result = borrowRecordMapper.insert(record);
        if (result <= 0) {
            throw new RuntimeException("借阅失败");
        }

        // 5. 减少图书库存
        int updateResult = bookMapper.decreaseQuantity(bookId, 1);
        if (updateResult <= 0) {
            throw new RuntimeException("更新图书库存失败");
        }

        return record.getId();
    }

    @Override
    @Transactional
    public boolean returnBook(Long recordId) {
        // 1. 查询借阅记录
        BorrowRecord record = borrowRecordMapper.findById(recordId);
        if (record == null) {
            throw new RuntimeException("借阅记录不存在");
        }
        if (record.getReturnDate() != null) {
            throw new RuntimeException("图书已归还");
        }

        // 2. 更新归还日期
        record.setReturnDate(LocalDateTime.now());
        int result = borrowRecordMapper.update(record);
        if (result <= 0) {
            throw new RuntimeException("归还失败");
        }

        // 3. 增加图书库存
        int updateResult = bookMapper.increaseQuantity(record.getBookId(), 1);
        if (updateResult <= 0) {
            throw new RuntimeException("更新图书库存失败");
        }

        return true;
    }

    @Override
    public BorrowRecord getBorrowRecordById(Long id) {
        return borrowRecordMapper.findById(id);
    }

    @Override
    public List<BorrowRecord> getBorrowRecordsByUserId(Long userId) {
        return borrowRecordMapper.findByUserId(userId);
    }

    @Override
    public List<BorrowRecord> getBorrowRecordsByBookId(Long bookId) {
        return borrowRecordMapper.findByBookId(bookId);
    }

    @Override
    public int getBorrowingCountByUserId(Long userId) {
        return borrowRecordMapper.countBorrowingByUserId(userId);
    }

    @Override
    public List<BorrowRecord> getBorrowingRecordsByUserId(Long userId) {
        return borrowRecordMapper.findBorrowingByUserId(userId);
    }

    @Override
    @Transactional
    public boolean deleteBorrowRecord(Long id) {
        // 先查询记录是否存在
        BorrowRecord record = borrowRecordMapper.findById(id);
        if (record == null) {
            return false;
        }

        // 如果记录未归还，需要先恢复库存
        if (record.getReturnDate() == null) {
            bookMapper.increaseQuantity(record.getBookId(), 1);
        }

        int result = borrowRecordMapper.delete(id);
        return result > 0;
    }

    @Override
    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRecordMapper.findAll();
    }
}