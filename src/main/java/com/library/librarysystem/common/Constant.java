package com.library.librarysystem.common;

/**
 * 系统常量类：管理用户类型、状态、借阅状态等固定值，避免硬编码
 */
public class Constant {
    // ========== 用户相关 ==========
    // 用户类型：1=普通读者，2=管理员
    public static final Integer USER_TYPE_READ = 1;
    public static final Integer USER_TYPE_ADMIN = 2;
    // 用户状态：1=正常，0=禁用
    public static final Integer USER_STATUS_NORMAL = 1;
    public static final Integer USER_STATUS_DISABLE = 0;

    // ========== 图书相关 ==========
    // 图书状态：1=可借阅，0=下架
    public static final Integer BOOK_STATUS_NORMAL = 1;
    public static final Integer BOOK_STATUS_DOWN = 0;

    // ========== 借阅相关 ==========
    // 借阅状态：1=未归还，2=已归还，3=逾期
    public static final Integer BORROW_STATUS_UNRETURN = 1;
    public static final Integer BORROW_STATUS_RETURNED = 2;
    public static final Integer BORROW_STATUS_OVERDUE = 3;
    // 默认借阅时长（30天）
    public static final Integer DEFAULT_BORROW_DAYS = 30;
}