package com.library.librarysystem.service.impl;

import com.library.librarysystem.common.Constant;
import com.library.librarysystem.entity.BorrowRecord;
import com.library.librarysystem.repository.BorrowRecordRepository;
import com.library.librarysystem.service.BookInfoService;
import com.library.librarysystem.service.BorrowRecordService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BorrowRecordServiceImpl implements BorrowRecordService {
    @Resource
    private BorrowRecordRepository borrowRecordRepository;
    @Resource
    private BookInfoService bookInfoService;

    @Override
    @Transactional
    public void borrowBook(Long userId, Long bookId) {
        // 1. 扣减图书库存
        bookInfoService.reduceStock(bookId);
        // 2. 创建借阅记录
        BorrowRecord record = new BorrowRecord();
        record.setUserId(userId);
        record.setBookId(bookId);
        record.setBorrowTime(LocalDateTime.now());
        // 3. 设置默认借阅截止时间（当前时间+30天）
        record.setDeadline(LocalDateTime.now().plusDays(Constant.DEFAULT_BORROW_DAYS));
        record.setStatus(Constant.BORROW_STATUS_UNRETURN);
        // 4. 保存记录
        borrowRecordRepository.save(record);
    }

    @Override
    @Transactional
    public void returnBook(Long recordId) {
        // 1. 查询借阅记录
        BorrowRecord record = getById(recordId);
        // 2. 校验状态：已归还/逾期未处理 不可重复归还
        if (record.getStatus().equals(Constant.BORROW_STATUS_RETURNED)) {
            throw new RuntimeException("该图书已归还，无需重复操作");
        }
        // 3. 更新归还信息
        record.setReturnTime(LocalDateTime.now());
        // 4. 判断是否逾期
        if (LocalDateTime.now().isAfter(record.getDeadline())) {
            record.setStatus(Constant.BORROW_STATUS_OVERDUE);
        } else {
            record.setStatus(Constant.BORROW_STATUS_RETURNED);
        }
        // 5. 恢复图书库存
        bookInfoService.addStock(record.getBookId());
        // 6. 保存更新
        borrowRecordRepository.save(record);
    }

    @Override
    public List<BorrowRecord> getByUserId(Long userId) {
        return borrowRecordRepository.findByUserId(userId);
    }

    @Override
    public List<BorrowRecord> getByUserIdAndStatus(Long userId, Integer status) {
        return borrowRecordRepository.findByUserIdAndStatus(userId, status);
    }

    @Override
    public List<BorrowRecord> getOverdueList() {
        return borrowRecordRepository.findByStatus(Constant.BORROW_STATUS_OVERDUE);
    }

    @Override
    public BorrowRecord getById(Long id) {
        return borrowRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("借阅记录不存在"));
    }
}