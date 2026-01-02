package com.library.librarysystem.controller;

import com.library.librarysystem.common.Result;
import com.library.librarysystem.entity.BookInfo;
import com.library.librarysystem.service.BookInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookInfoController {
    @Resource
    private BookInfoService bookInfoService;

    /**
     * 查询所有可借阅图书
     * GET /api/book/list
     */
    @GetMapping("/list")
    public Result<List<BookInfo>> getBookList() {
        List<BookInfo> list = bookInfoService.findAllNormal();
        return Result.success(list);
    }

    /**
     * 根据ID查询图书详情
     * GET /api/book/info/{id}
     */
    @GetMapping("/info/{id}")
    public Result<BookInfo> getBookInfo(@PathVariable Long id) {
        try {
            BookInfo book = bookInfoService.getById(id);
            return Result.success(book);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 图书搜索（书名/作者/ISBN）
     * GET /api/book/search?keyword=xxx
     */
    @GetMapping("/search")
    public Result<List<BookInfo>> searchBook(@RequestParam String keyword) {
        List<BookInfo> list = bookInfoService.search(keyword);
        return Result.success(list);
    }

    /**
     * 根据分类查询图书
     * GET /api/book/category?category=xxx
     */
    @GetMapping("/category")
    public Result<List<BookInfo>> getBookByCategory(@RequestParam String category) {
        List<BookInfo> list = bookInfoService.findByCategory(category);
        return Result.success(list);
    }

    // ========== 以下是管理员接口 ==========

    /**
     * 查询所有图书（管理员）
     * GET /api/book/admin/list
     */
    @GetMapping("/admin/list")
    public Result<List<BookInfo>> getAllBooks() {
        List<BookInfo> list = bookInfoService.findAll();
        return Result.success(list);
    }

    /**
     * 添加图书（管理员）
     * POST /api/book/admin/add
     */
    @PostMapping("/admin/add")
    public Result<BookInfo> addBook(@RequestBody BookInfo bookInfo) {
        try {
            BookInfo newBook = bookInfoService.addBook(bookInfo);
            return Result.success(newBook);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 更新图书（管理员）
     * POST /api/book/admin/update
     */
    @PostMapping("/admin/update")
    public Result<BookInfo> updateBook(@RequestBody BookInfo bookInfo) {
        try {
            BookInfo updatedBook = bookInfoService.updateBook(bookInfo);
            return Result.success(updatedBook);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 删除/下架图书（管理员）
     * DELETE /api/book/admin/delete/{id}
     */
    @DeleteMapping("/admin/delete/{id}")
    public Result<Void> deleteBook(@PathVariable Long id) {
        try {
            bookInfoService.deleteBook(id);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
}