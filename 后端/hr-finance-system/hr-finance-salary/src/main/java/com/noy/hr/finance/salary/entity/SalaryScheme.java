package com.noy.hr.finance.salary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("salary_scheme")
@Data
public class SalaryScheme {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: scheme_code — 薪资方案编码 */
    @TableField("scheme_code")
    private String schemeCode;

    /** 列名: name — 薪资方案名称 */
    @TableField("name")
    private String name;

    /** 列名: effective_date — 生效日期 */
    @TableField("effective_date")
    private LocalDate effectiveDate;

    /** 列名: status — 状态：0-停用；1-启用 */
    @TableField("status")
    private Integer status;

    /** 列名: description — 方案说明 */
    @TableField("description")
    private String description;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}