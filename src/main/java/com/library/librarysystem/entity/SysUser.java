package com.library.librarysystem.entity;

import com.library.librarysystem.common.Constant;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "sys_user") // 映射数据库表名
@DynamicInsert // 插入时自动填充默认值
@DynamicUpdate // 更新时只更新变化字段
public class SysUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 主键自增（MySQL）
    private Long id; // 用户唯一ID

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username; // 登录账号(唯一)

    @Column(name = "password", nullable = false, length = 100)
    private String password; // 登录密码

    @Column(name = "nickname", nullable = false, length = 50)
    private String nickname; // 用户昵称/真实姓名

    @Column(name = "phone", length = 20)
    private String phone; // 联系电话

    @Column(name = "email", length = 50)
    private String email; // 邮箱

    @Column(name = "user_type", nullable = false)
    private Integer userType = Constant.USER_TYPE_READ; // 用户类型，默认普通读者

    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime; // 创建时间

    @Column(name = "status", nullable = false)
    private Integer status = Constant.USER_STATUS_NORMAL; // 状态，默认正常
}