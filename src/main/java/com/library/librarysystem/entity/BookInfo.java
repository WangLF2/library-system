package com.library.librarysystem.entity;

import com.library.librarysystem.common.Constant;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "book_info")
@DynamicInsert
@DynamicUpdate
public class BookInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 图书唯一ID

    @Column(name = "book_name", nullable = false, length = 100)
    private String bookName; // 图书名称

    @Column(name = "author", nullable = false, length = 50)
    private String author; // 作者

    @Column(name = "isbn", nullable = false, unique = true, length = 30)
    private String isbn; // ISBN编号(图书唯一标识)

    @Column(name = "publisher", nullable = false, length = 50)
    private String publisher; // 出版社

    @Column(name = "publish_time")
    private LocalDate publishTime; // 出版日期

    @Column(name = "category", nullable = false, length = 30)
    private String category; // 图书分类

    @Column(name = "stock", nullable = false)
    private Integer stock = 0; // 库存数量

    @Column(name = "description", length = 500)
    private String description; // 图书简介

    @Column(name = "status", nullable = false)
    private Integer status = Constant.BOOK_STATUS_NORMAL; // 状态，默认可借阅
}