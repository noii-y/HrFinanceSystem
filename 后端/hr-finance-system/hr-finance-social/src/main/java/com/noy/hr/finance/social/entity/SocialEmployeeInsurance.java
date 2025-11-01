package com.noy.hr.finance.social.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("social_employee_insurance")
@Data
public class SocialEmployeeInsurance {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: employee_id — 员工ID */
    @TableField("employee_id")
    private Long employeeId;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: scheme_id — 参保方案ID */
    @TableField("scheme_id")
    private Long schemeId;

    /** 列名: start_month — 参保开始月份（YYYY-MM） */
    @TableField("start_month")
    private String startMonth;

    /** 列名: end_month — 参保结束月份（YYYY-MM，可空） */
    @TableField("end_month")
    private String endMonth;

    /** 列名: base_amount — 个人参保基数 */
    @TableField("base_amount")
    private BigDecimal baseAmount;

    /** 列名: status — 参保状态：0-停保；1-在保；2-暂停 */
    @TableField("status")
    private Integer status;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}