package com.library.librarysystem.repository;

import com.library.librarysystem.entity.SysUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 用户数据访问层：JPA自动实现CRUD，无需手写SQL
 */
@Repository
public interface SysUserRepository extends JpaRepository<SysUser, Long> {
    // 根据用户名查询用户（登录/账号校验）
    Optional<SysUser> findByUsername(String username);

    // 根据用户名+状态查询（校验账号是否可用）
    Optional<SysUser> findByUsernameAndStatus(String username, Integer status);
}