package com.shiguang.takeout.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果 {code, msg, data}
 *
 * code 取值见 {@link ResultCode} 枚举：
 *   code = 200   成功
 *   code = 400   参数错误（空用户名、手机号格式不对等）
 *   code = 4001  账号或密码错误
 *   code = 401   未登录 / 登录已失效
 *   code = 4000  其他业务失败
 *   code = 500   服务器内部错误
 *
 * 为什么要统一？前端只需要判断 code，不用为每个接口写一套错误处理。
 */
@Data
public class Result<T> implements Serializable {

    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success() {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = ResultCode.SUCCESS.getMsg();
        return r;
    }

    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = ResultCode.SUCCESS.getMsg();
        r.data = data;
        return r;
    }

    public static <T> Result<T> success(String msg, T data) {
        Result<T> r = new Result<>();
        r.code = ResultCode.SUCCESS.getCode();
        r.msg = msg;
        r.data = data;
        return r;
    }

    public static <T> Result<T> error(ResultCode resultCode) {
        Result<T> r = new Result<>();
        r.code = resultCode.getCode();
        r.msg = resultCode.getMsg();
        return r;
    }

    public static <T> Result<T> error(ResultCode resultCode, String msg) {
        Result<T> r = new Result<>();
        r.code = resultCode.getCode();
        r.msg = msg;
        return r;
    }

    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> r = new Result<>();
        r.code = code;
        r.msg = msg;
        return r;
    }

    /** 只给文案、不指定状态码时，按普通业务异常处理 */
    public static <T> Result<T> error(String msg) {
        Result<T> r = new Result<>();
        r.code = ResultCode.BUSINESS_ERROR.getCode();
        r.msg = msg;
        return r;
    }
}
