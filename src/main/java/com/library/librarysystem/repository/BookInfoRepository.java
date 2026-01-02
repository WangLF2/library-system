package com.library.librarysystem.repository;

import com.library.librarysystem.entity.BookInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * 图书数据访问层 - 完整配置版（修复后）
 */
@Repository // 必须加！声明为持久层组件，让Spring扫描到
public interface BookInfoRepository extends JpaRepository<BookInfo, Long> { // 泛型：实体类 + 主键类型
    // ✅ 根据ISBN查询图书（唯一校验）
    Optional<BookInfo> findByIsbn(String isbn);

    // ✅ 根据图书名称模糊查询 + 状态筛选
    List<BookInfo> findByBookNameLikeAndStatus(String bookName, Integer status);

    // ✅ 根据分类+状态查询图书（核心修复：方法名严格匹配实体属性）
    List<BookInfo> findByCategoryAndStatus(String category, Integer status);

    // ✅ 【新增】根据状态查询图书（解决你的报错核心方法）
    List<BookInfo> findByStatus(Integer status);

    // ✅ 图书搜索：书名/作者/ISBN模糊匹配（自定义SQL查询）
    @Query("SELECT b FROM BookInfo b WHERE (b.bookName LIKE %:keyword% OR b.author LIKE %:keyword% OR b.isbn LIKE %:keyword%) AND b.status = 1")
    List<BookInfo> searchBook(@Param("keyword") String keyword);
}