package com.example.demo.mapper;


import com.example.demo.pojo.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper  {
    /*根据id获取数据*/
    @Select("SELECT * FROM book WHERE id = #{id}")
    Book getBookById(Long id);

    /*获取所有图书信息*/
    @Select("SELECT " +
            "id, " +
            "title, " +
            "author, " +
            "isbn, " +
            "published_date AS publishedDate, " +
            "cover_url AS coverUrl, " +
            "created_by AS createdBy, " +
            "created_at AS createdAt, " +
            "updated_at AS updatedAt, " +
            "quantity " +
            "FROM book")
    List<Book> getAllBooks();

    /*插入数据*/
    @Insert("INSERT INTO book (title, author, isbn, published_date, cover_url, quantity, created_by, created_at, updated_at) " +
            "VALUES (#{book.title}, #{book.author}, #{book.isbn}, #{book.publishedDate}, #{book.coverUrl}, #{book.quantity}, #{book.createdBy}, NOW(), NOW())")
    boolean addBook(@Param("book") Book book);

    /*更新数据*/
    @Insert("UPDATE book SET title = #{title}, author = #{author}, isbn = #{isbn}, published_date = #{publishedDate}, cover_url = #{coverUrl}, quantity = #{quantity}, updated_at = #{updatedAt} WHERE id = #{id}")
    boolean updateBook(Book book);

    /*判断图书id是否存在*/
    @Select("SELECT EXISTS (SELECT 1 FROM book WHERE isbn = #{isbn})")
    boolean existsByIsbn(@Param("isbn") String isbn);

    //写删除 方法
    @Insert("DELETE FROM book WHERE id = #{id}")
    boolean deleteBook(Long id);

       /**
     * 减少图书库存数量
     * 通过SQL UPDATE语句将指定ID的图书库存数量减少指定的数量
     *
     * @param id 图书的唯一标识符
     * @param amount 要减少的库存数量
     * @return 受影响的记录行数，通常为1表示更新成功，0表示未找到对应记录
     */
    @Update("UPDATE book SET quantity = quantity - #{amount} WHERE id = #{id}")
    int decreaseQuantity(@Param("id") Long id, @Param("amount") int amount);

    /**
     * 增加指定书籍的库存数量
     *
     * @param id 书籍的唯一标识符
     * @param amount 要增加的库存数量
     * @return 更新操作影响的记录数，成功更新返回1，未找到对应记录返回0
     */
    @Update("UPDATE book SET quantity = quantity + #{amount} WHERE id = #{id}")
    int increaseQuantity(@Param("id") Long id, @Param("amount") int amount);

}