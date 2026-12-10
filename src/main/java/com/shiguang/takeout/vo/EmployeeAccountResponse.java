package com.shiguang.takeout.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 按编号查询账号 —— 返回给前端的账号信息
 *
 * 对照参考项目的 EmployeeAccountResponse：
 *   id          账号编号
 *   username    登录账号
 *   displayName 展示姓名（对应 employee 表的 name）
 *
 * 同样不返回 password、phone、role 等无关字段。
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeAccountResponse {

    private Long id;

    private String username;

    private String displayName;
}
