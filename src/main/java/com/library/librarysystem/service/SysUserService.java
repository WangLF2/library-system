package com.library.librarysystem.service;

import com.library.librarysystem.entity.SysUser;

public interface SysUserService {
    // 用户注册：创建新用户
    SysUser register(SysUser user);

    // 用户登录：账号+密码校验
    SysUser login(String username, String password);

    // 根据用户名查询用户
    SysUser getByUsername(String username);

    // 根据ID查询用户
    SysUser getById(Long id);
}