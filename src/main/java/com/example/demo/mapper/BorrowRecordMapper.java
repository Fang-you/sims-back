package com.example.demo.mapper;

import com.example.demo.pojo.BorrowRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BorrowRecordMapper {
    @Insert("INSERT INTO borrow_record (book_id, user_id, borrow_date) VALUES (#{bookId}, #{userId}, #{borrowDate})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(BorrowRecord record);

    @Update("UPDATE borrow_record SET return_date = #{returnDate} WHERE id = #{id}")
    int update(BorrowRecord record);

    @Select("SELECT * FROM borrow_record WHERE id = #{id}")
    BorrowRecord findById(Long id);

    @Select("SELECT * FROM borrow_record WHERE user_id = #{userId}")
    List<BorrowRecord> findByUserId(Long userId);

    @Select("SELECT * FROM borrow_record WHERE book_id = #{bookId}")
    List<BorrowRecord> findByBookId(Long bookId);

    @Select("SELECT COUNT(*) FROM borrow_record WHERE user_id = #{userId} AND return_date IS NULL")
    int countBorrowingByUserId(Long userId);

    @Delete("DELETE FROM borrow_record WHERE id = #{id}")
    int delete(Long id);

    @Select("SELECT * FROM borrow_record")
    List<BorrowRecord> findAll();

    @Select("SELECT * FROM borrow_record WHERE user_id = #{userId} AND return_date IS NULL")
    List<BorrowRecord> findBorrowingByUserId(Long userId);
}