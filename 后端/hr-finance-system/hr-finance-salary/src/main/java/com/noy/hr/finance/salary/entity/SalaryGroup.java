package com.noy.hr.finance.salary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("salary_group")
@Data
public class SalaryGroup {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: group_code — 薪资组编码 */
    @TableField("group_code")
    private String groupCode;

    /** 列名: name — 薪资组名称 */
    @TableField("name")
    private String name;

    /** 列名: scheme_id — 关联薪资方案ID */
    @TableField("scheme_id")
    private Long schemeId;

    /** 列名: dept_id — 适用部门ID（可空） */
    @TableField("dept_id")
    private Long deptId;

    /** 列名: cycle — 核算周期：1-月度；2-季度；3-年度 */
    @TableField("cycle")
    private Integer cycle;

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