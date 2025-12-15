package com.example.demo.service;

import com.example.demo.pojo.Book;

import java.util.List;

public interface BookService {

    /* 根据ID获取图书*/
    Book getBookById(Long id);

    /*获取所有图书*/
    List<Book> getAllBooks();

    /*新增图书*/
    boolean addBook(Book book);
    /*** 更新图书信息*/
    boolean updateBook(Book book);
    /*增加图书库存数量*/
    boolean increaseQuantity(Long id, Integer amount);

    boolean deleteBook(Long id);

    interface BorrowRecordService {
    }
}