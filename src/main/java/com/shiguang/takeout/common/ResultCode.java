package com.shiguang.takeout.common;

/**
 * 统一响应状态码枚举
 *
 * 全项目约定一套 code，前端只需要按 code 判断分支：
 *   200    成功
 *   400    参数错误（@Valid 不通过：空用户名、手机号格式不对……）
 *   4001   账号或密码错误（登录失败）
 *   401    未登录 / 登录已失效
 *   4000   其他业务异常
 *   500    服务器内部错误
 */
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    PARAM_ERROR(400, "参数错误"),
    PASSWORD_ERROR(4001, "账号或密码错误"),
    BUSINESS_ERROR(4000, "业务异常"),
    UNAUTHORIZED(401, "登录已失效，请重新登录"),
    SYSTEM_ERROR(500, "服务器开小差了");

    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
