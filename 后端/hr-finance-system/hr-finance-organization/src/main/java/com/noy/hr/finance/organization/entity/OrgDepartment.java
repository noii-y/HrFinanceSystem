package com.noy.hr.finance.organization.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("org_department")
@Data
public class OrgDepartment {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: dept_code — 部门编码 */
    @TableField("dept_code")
    private String deptCode;

    /** 列名: name — 部门名称 */
    @TableField("name")
    private String name;

    /** 列名: parent_id — 上级部门ID */
    @TableField("parent_id")
    private Long parentId;

    /** 列名: leader_employee_id — 部门负责人员工ID */
    @TableField("leader_employee_id")
    private Long leaderEmployeeId;

    /** 列名: status — 状态：0-停用；1-启用 */
    @TableField("status")
    private Integer status;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}