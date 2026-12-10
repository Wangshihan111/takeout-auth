package com.shiguang.takeout.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 按编号查询账号 —— 外层统一响应体
 *
 * 字段对照参考项目：code / message / data
 * （注意：本项目其它接口用的是 msg，这个查询接口按参考项目用 message）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeAccountResult {

    private Integer code;

    private String message;

    private EmployeeAccountResponse data;

    /** 成功：code=200，message=操作成功 */
    public static EmployeeAccountResult success(EmployeeAccountResponse data) {
        return new EmployeeAccountResult(200, "操作成功", data);
    }

    /** 失败：自定义状态码和提示文案，data 为空 */
    public static EmployeeAccountResult fail(Integer code, String message) {
        return new EmployeeAccountResult(code, message, null);
    }
}
