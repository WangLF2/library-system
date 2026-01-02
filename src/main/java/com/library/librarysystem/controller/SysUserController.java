package com.library.librarysystem.controller;

import com.library.librarysystem.common.Result;
import com.library.librarysystem.entity.SysUser;
import com.library.librarysystem.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user") // 接口统一前缀
public class SysUserController {
    @Resource
    private SysUserService sysUserService;

    /**
     * 用户注册接口
     * POST /api/user/register
     */
    @PostMapping("/register")
    public Result<SysUser> register(@RequestBody SysUser user) {
        try {
            SysUser newUser = sysUserService.register(user);
            newUser.setPassword(null); // 密码脱敏
            return Result.success(newUser);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 用户登录接口
     * POST /api/user/login
     */
    @PostMapping("/login")
    public Result<SysUser> login(@RequestBody Map<String, String> loginData) {
        try {
            String username = loginData.get("username");
            String password = loginData.get("password");
            SysUser user = sysUserService.login(username, password);
            user.setPassword(null); // 密码脱敏
            return Result.success(user);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 根据ID查询用户信息
     * POST /api/user/info
     */
    @PostMapping("/info")
    public Result<SysUser> getUserInfo(@RequestParam Long id) {
        try {
            SysUser user = sysUserService.getById(id);
            user.setPassword(null); // 密码脱敏
            return Result.success(user);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
}