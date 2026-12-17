package com.shiguang.takeout.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * 全局异常处理
 *
 * 这些异常在这里被「翻译」成统一的 Result：
 *   1. BusinessException        —— 业务规则不满足（密码错、账号禁用、验证码错），状态码随异常携带
 *   2. 参数校验异常              —— @Valid 不通过（用户名/手机号为空、格式不对），code = 400
 *   3. DuplicateKeyException    —— 数据库唯一索引冲突（并发注册同一手机号）
 *   4. Exception 兜底           —— 没预料到的系统错误，code = 500
 *
 * 注意第 3 条：这就是「数据库兜底」真正生效的地方。
 * 应用层查重没拦住，最终由唯一索引拦住，这里把异常转成一句人话。
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** 业务异常：状态码和消息都从异常里取 */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusiness(BusinessException e) {
        log.warn("业务异常: code={}, {}", e.getCode(), e.getMessage());
        return Result.error(e.getCode(), e.getMessage());
    }

    /** 参数校验失败：code = 400，取出第一条校验消息，比如「请输入账号」 */
    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    public Result<Void> handleValid(Exception e) {
        String msg = ResultCode.PARAM_ERROR.getMsg();
        if (e instanceof MethodArgumentNotValidException ex && ex.getBindingResult().getFieldError() != null) {
            msg = ex.getBindingResult().getFieldError().getDefaultMessage();
        } else if (e instanceof BindException ex && ex.getFieldError() != null) {
            msg = ex.getFieldError().getDefaultMessage();
        }
        return Result.error(ResultCode.PARAM_ERROR, msg);
    }

    /** 路径/查询参数类型不匹配（比如 status 传了 abc 而要求 Integer）：code = 400 */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result<Void> handleTypeMismatch(MethodArgumentTypeMismatchException e) {
        log.warn("参数类型不匹配: name={}, value={}", e.getName(), e.getValue());
        return Result.error(ResultCode.PARAM_ERROR, "参数类型错误，数字参数请传入合法整数");
    }

    /** 请求体缺失或不是合法 JSON（比如批量停用时没传数组）：code = 400 */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Void> handleNotReadable(HttpMessageNotReadableException e) {
        log.warn("请求体不可读: {}", e.getMessage());
        return Result.error(ResultCode.PARAM_ERROR, "请求体格式错误，请传入 JSON 数组");
    }

    /** 唯一索引冲突：并发注册同一手机号时，第二条 insert 会走到这里 */
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Void> handleDuplicate(DuplicateKeyException e) {
        log.warn("唯一约束冲突: {}", e.getMessage());
        return Result.error(ResultCode.BUSINESS_ERROR, "该手机号已注册，请直接登录");
    }

    /** 兜底：任何没预料到的异常，code = 500 */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleOther(Exception e) {
        log.error("系统异常", e);
        return Result.error(ResultCode.SYSTEM_ERROR, "服务器开小差了：" + e.getMessage());
    }
}
