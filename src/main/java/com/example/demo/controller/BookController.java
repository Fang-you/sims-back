package com.example.demo.controller;

import com.example.demo.pojo.Book;
import com.example.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")

public class BookController {
    @Autowired
    private BookService bookService;

    /**
     * 新增图书
     */
    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        try {
            boolean result = bookService.addBook(book);
            if (result) {
                return ResponseEntity.ok("图书添加成功");
            } else {
                return ResponseEntity.badRequest().body("图书添加失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 增加图书库存数量
     */
    @PostMapping("/{id}/increase-quantity")
    public ResponseEntity<?> increaseQuantity(
            @PathVariable Long id,
            @RequestParam Integer amount) {
        try {
            boolean result = bookService.increaseQuantity(id, amount);
            if (result) {
                return ResponseEntity.ok("库存增加成功");
            } else {
                return ResponseEntity.badRequest().body("库存增加失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 根据ID获取图书
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            return ResponseEntity.ok(book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 获取所有图书
     */
    @GetMapping
    public ResponseEntity list()  {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    /**
     * 更新图书信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book book) {
        try {
            book.setId(id);
            boolean result = bookService.updateBook(book);
            if (result) {
                return ResponseEntity.ok("图书更新成功");
            } else {
                return ResponseEntity.badRequest().body("图书更新失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 删除图书
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        try {
            boolean result = bookService.deleteBook(id);
            if (result) {
                return ResponseEntity.ok("图书删除成功");
            } else {
                return ResponseEntity.badRequest().body("图书删除失败");
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}