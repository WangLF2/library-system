package com.library.librarysystem.entity;

import com.library.librarysystem.common.Constant;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "borrow_record")
@DynamicInsert
@DynamicUpdate
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 借阅记录ID

    @Column(name = "user_id", nullable = false)
    private Long userId; // 关联用户ID

    @Column(name = "book_id", nullable = false)
    private Long bookId; // 关联图书ID

    @Column(name = "borrow_time", nullable = false, updatable = false)
    private LocalDateTime borrowTime; // 借阅时间

    @Column(name = "return_time")
    private LocalDateTime returnTime; // 实际归还时间(未归还为NULL)

    @Column(name = "deadline", nullable = false)
    private LocalDateTime deadline; // 借阅截止时间

    @Column(name = "status", nullable = false)
    private Integer status = Constant.BORROW_STATUS_UNRETURN; // 状态，默认未归还
}