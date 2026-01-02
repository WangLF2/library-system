package com.library.librarysystem.controller;

import com.library.librarysystem.common.Result;
import com.library.librarysystem.entity.BorrowRecord;
import com.library.librarysystem.service.BorrowRecordService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrow")
public class BorrowRecordController {
    @Resource
    private BorrowRecordService borrowRecordService;

    /**
     * 发起借阅申请
     * POST /api/borrow/borrow
     */
    @PostMapping("/borrow")
    public Result<Void> borrowBook(@RequestBody Map<String, Long> params) {
        try {
            Long userId = params.get("userId");
            Long bookId = params.get("bookId");
            borrowRecordService.borrowBook(userId, bookId);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 归还图书
     * POST /api/borrow/return/{recordId}
     */
    @PostMapping("/return/{recordId}")
    public Result<Void> returnBook(@PathVariable Long recordId) {
        try {
            borrowRecordService.returnBook(recordId);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 根据用户ID查询借阅记录
     * GET /api/borrow/my/{userId}
     */
    @GetMapping("/my/{userId}")
    public Result<List<BorrowRecord>> getMyBorrowList(@PathVariable Long userId) {
        List<BorrowRecord> list = borrowRecordService.getByUserId(userId);
        return Result.success(list);
    }

    /**
     * 查询逾期记录
     * GET /api/borrow/overdue
     */
    @GetMapping("/overdue")
    public Result<List<BorrowRecord>> getOverdueList() {
        List<BorrowRecord> list = borrowRecordService.getOverdueList();
        return Result.success(list);
    }
}