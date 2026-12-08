package com.shiguang.takeout.common;

/**
 * 业务异常
 *
 * 用法：service 层发现业务规则不满足时抛出，不用写 try-catch ——
 * 由 {@link GlobalExceptionHandler} 统一捕获并转成 Result.error(code, msg)。
 *
 * 异常可以携带自己的状态码：
 *   登录账号不存在 / 密码错 → ResultCode.PASSWORD_ERROR（4001）
 *   其他业务规则不满足     → ResultCode.BUSINESS_ERROR（4000）
 *
 * 好处：业务代码只关心「什么时候该拦」，不关心「怎么返回给前端」。
 */
public class BusinessException extends RuntimeException {

    private final Integer code;

    /** 只给消息：按普通业务异常处理（4000） */
    public BusinessException(String message) {
        this(ResultCode.BUSINESS_ERROR, message);
    }

    /** 给枚举：消息取枚举自带的默认文案 */
    public BusinessException(ResultCode resultCode) {
        this(resultCode, resultCode.getMsg());
    }

    /** 给枚举 + 自定义消息：状态码用枚举的，文案用传入的 */
    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }

    public Integer getCode() {
        return code;
    }
}
