package com.example.demo.service.impl;

import com.example.demo.mapper.BookMapper;
import com.example.demo.pojo.Book;
import com.example.demo.service.BookService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private  BookMapper bookMapper;

    @Override
    public Book getBookById(Long id) {
        return  bookMapper.getBookById(id);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookMapper.getAllBooks();
    }

    @Override
    @Transactional
    /*新增图书*/
    public boolean addBook(Book book) {
        // 检查ISBN是否已存在
        if (existsByIsbn(book.getIsbn())) {
            throw new RuntimeException("ISBN已存在: " + book.getIsbn());
        }
        return bookMapper.addBook(book);
    }

    private boolean existsByIsbn(String isbn) {
        return bookMapper.existsByIsbn(isbn);
    }


    /*** 更新图书信息*/
    @Override
    @Transactional
    public boolean updateBook(Book book) {
        return bookMapper.updateBook(book);
    }

    @Override
    @Transactional
    public boolean increaseQuantity(Long id, Integer amount) {
        Book book = getBookById(id);
        if (book == null) {
            throw new RuntimeException("图书不存在，ID: " + id);
        }
        if (amount <= 0) {
            throw new RuntimeException("增加数量必须大于0");
        }
        book.setQuantity(book.getQuantity() + amount);
        return updateBook(book);
    }

    @Override
    public boolean deleteBook(Long id) {
        return bookMapper.deleteBook(id);

    }

}
