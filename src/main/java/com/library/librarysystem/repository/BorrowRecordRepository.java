package com.library.librarysystem.repository;

import com.library.librarysystem.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    // 根据用户ID查询借阅记录
    List<BorrowRecord> findByUserId(Long userId);

    // 根据用户ID+借阅状态查询
    List<BorrowRecord> findByUserIdAndStatus(Long userId, Integer status);

    // 根据图书ID+借阅状态查询（校验图书是否被借阅）
    List<BorrowRecord> findByBookIdAndStatus(Long bookId, Integer status);

    // 根据借阅状态查询所有记录
    List<BorrowRecord> findByStatus(Integer status);
}