package com.library.librarysystem.service;

import com.library.librarysystem.entity.BookInfo;

import java.util.List;

public interface BookInfoService {
    // 查询所有可借阅图书
    List<BookInfo> findAllNormal();

    // 查询所有图书（管理员）
    List<BookInfo> findAll();

    // 根据ID查询图书
    BookInfo getById(Long id);

    // 根据ID查询图书（不校验状态，管理员用）
    BookInfo getByIdForAdmin(Long id);

    // 图书搜索（书名/作者/ISBN模糊匹配）
    List<BookInfo> search(String keyword);

    // 根据分类查询图书
    List<BookInfo> findByCategory(String category);

    // 添加图书（管理员）
    BookInfo addBook(BookInfo bookInfo);

    // 更新图书信息（管理员）
    BookInfo updateBook(BookInfo bookInfo);

    // 删除/下架图书（管理员）
    void deleteBook(Long bookId);

    // 扣减图书库存（借阅时调用）
    void reduceStock(Long bookId);

    // 恢复图书库存（归还时调用）
    void addStock(Long bookId);
}