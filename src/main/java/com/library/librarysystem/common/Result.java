package com.library.librarysystem.common;

import lombok.Data;

/**
 * 全局统一响应结果类
 * 所有Controller接口返回此对象，前端统一解析code/msg/data
 */
@Data
public class Result<T> {
    // 响应状态码：200成功  500失败  400参数错误  401未登录/权限不足
    private Integer code;
    // 响应提示信息
    private String msg;
    // 响应数据（泛型，支持任意类型：对象/数组/字符串）
    private T data;

    // ========== 静态工具方法（简化调用） ==========
    // 成功-无返回数据
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        return result;
    }

    // 成功-带返回数据
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 失败-自定义提示信息
    public static <T> Result<T> fail(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    // 失败-自定义状态码+提示信息
    public static <T> Result<T> fail(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}