package com.library.librarysystem.service.impl;

import com.library.librarysystem.common.Constant;
import com.library.librarysystem.common.Result;
import com.library.librarysystem.entity.SysUser;
import com.library.librarysystem.repository.SysUserRepository;
import com.library.librarysystem.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class SysUserServiceImpl implements SysUserService {
    @Resource
    private SysUserRepository sysUserRepository;

    @Override
    @Transactional
    public SysUser register(SysUser user) {
        // 1. 校验用户名是否已存在
        Optional<SysUser> existUser = sysUserRepository.findByUsername(user.getUsername());
        if (existUser.isPresent()) {
            throw new RuntimeException("用户名已存在，请更换");
        }
        // 2. 设置默认值
        if (user.getUserType() == null) {
            user.setUserType(Constant.USER_TYPE_READ); // 默认普通读者
        }
        if (user.getStatus() == null) {
            user.setStatus(Constant.USER_STATUS_NORMAL); // 默认正常状态
        }
        user.setCreateTime(LocalDateTime.now());
        // 3. 保存用户（生产环境建议对密码加密）
        return sysUserRepository.save(user);
    }

    @Override
    public SysUser login(String username, String password) {
        // 1. 查询用户（账号+正常状态）
        Optional<SysUser> userOpt = sysUserRepository.findByUsernameAndStatus(username, Constant.USER_STATUS_NORMAL);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("账号不存在或已被禁用");
        }
        // 2. 密码校验（开发阶段明文，生产建议加密：BCrypt）
        SysUser user = userOpt.get();
        if (!password.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        return user;
    }

    @Override
    public SysUser getByUsername(String username) {
        return sysUserRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    @Override
    public SysUser getById(Long id) {
        return sysUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
}