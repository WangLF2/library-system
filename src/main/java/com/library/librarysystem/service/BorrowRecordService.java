package com.library.librarysystem.service;

import com.library.librarysystem.entity.BorrowRecord;

import java.util.List;

public interface BorrowRecordService {
    // 发起借阅申请
    void borrowBook(Long userId, Long bookId);

    // 归还图书
    void returnBook(Long recordId);

    // 根据用户ID查询借阅记录
    List<BorrowRecord> getByUserId(Long userId);

    // 根据用户ID+状态查询借阅记录
    List<BorrowRecord> getByUserIdAndStatus(Long userId, Integer status);

    // 查询所有逾期记录
    List<BorrowRecord> getOverdueList();

    // 根据ID查询借阅记录
    BorrowRecord getById(Long id);
}