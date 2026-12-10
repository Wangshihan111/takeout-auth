package com.shiguang.takeout.controller;

import com.shiguang.takeout.entity.Employee;
import com.shiguang.takeout.service.EmployeeService;
import com.shiguang.takeout.vo.EmployeeAccountResponse;
import com.shiguang.takeout.vo.EmployeeAccountResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 按编号查询账号（对照参考项目的 EmployeeController）
 *
 * 地址：GET /api/admin/employees?id=2
 *
 * 三种结果：
 *   ① 编号合法且能查到  → HTTP 200，body code=200，data 有账号信息
 *   ② 编号合法但查不到  → HTTP 404，body code=404，data=null
 *   ③ 编号缺失 / 非数字 / 小于 1 → HTTP 400，body code=400
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class EmployeeAccountController {

    private final EmployeeService employeeService;

    /**
     * 按编号查账号
     *
     * 编号先用 String 接，再自己解析成 Long —— 这样空值、非数字、小于 1
     * 都能在控制器里统一转成 400，而不是抛到全局异常处理里。
     */
    @GetMapping("/employees")
    public ResponseEntity<EmployeeAccountResult> findById(
            @RequestParam(name = "id", required = false) String id) {

        long employeeId;
        try {
            employeeId = Long.parseLong(id == null ? "" : id.trim());
        } catch (NumberFormatException e) {
            return invalidId();
        }
        if (employeeId < 1) {
            return invalidId();
        }

        Employee employee = employeeService.getById(employeeId);
        if (employee == null) {
            return ResponseEntity.status(404)
                    .body(EmployeeAccountResult.fail(404, "账号不存在"));
        }

        EmployeeAccountResponse data = new EmployeeAccountResponse(
                employee.getId(),
                employee.getUsername(),
                employee.getName());
        return ResponseEntity.ok(EmployeeAccountResult.success(data));
    }

    /** 编号不合法（缺失 / 非数字 / 小于 1）：HTTP 400 */
    private ResponseEntity<EmployeeAccountResult> invalidId() {
        return ResponseEntity.badRequest()
                .body(EmployeeAccountResult.fail(400, "编号不合法"));
    }
}
