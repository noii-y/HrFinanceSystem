package com.noy.hr.finance.salary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("salary_result")
@Data
public class SalaryResult {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: batch_id — 核算批次ID */
    @TableField("batch_id")
    private Long batchId;

    /** 列名: employee_id — 员工ID */
    @TableField("employee_id")
    private Long employeeId;

    /** 列名: gross_amount — 应发金额 */
    @TableField("gross_amount")
    private BigDecimal grossAmount;

    /** 列名: net_amount — 实发金额 */
    @TableField("net_amount")
    private BigDecimal netAmount;

    /** 列名: tax_amount — 个税金额 */
    @TableField("tax_amount")
    private BigDecimal taxAmount;

    /** 列名: social_amount — 社保公积金合计 */
    @TableField("social_amount")
    private BigDecimal socialAmount;

    /** 列名: details_json — 明细项JSON（各薪资项结果） */
    @TableField("details_json")
    private String detailsJson;

    /** 列名: issued — 是否已发放：0-否；1-是 */
    @TableField("issued")
    private Integer issued;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}