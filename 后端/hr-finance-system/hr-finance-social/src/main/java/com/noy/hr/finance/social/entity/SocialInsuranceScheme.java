package com.noy.hr.finance.social.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("social_insurance_scheme")
@Data
public class SocialInsuranceScheme {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: scheme_code — 社保方案编码 */
    @TableField("scheme_code")
    private String schemeCode;

    /** 列名: name — 社保方案名称 */
    @TableField("name")
    private String name;

    /** 列名: region_code — 参保地编码（城市/地区代码） */
    @TableField("region_code")
    private String regionCode;

    /** 列名: base_lower — 社保基数下限 */
    @TableField("base_lower")
    private BigDecimal baseLower;

    /** 列名: base_upper — 社保基数上限 */
    @TableField("base_upper")
    private BigDecimal baseUpper;

    /** 列名: pension_rate_emp — 养老保险-个人比例(%) */
    @TableField("pension_rate_emp")
    private BigDecimal pensionRateEmp;

    /** 列名: pension_rate_cmp — 养老保险-公司比例(%) */
    @TableField("pension_rate_cmp")
    private BigDecimal pensionRateCmp;

    /** 列名: medical_rate_emp — 医疗保险-个人比例(%) */
    @TableField("medical_rate_emp")
    private BigDecimal medicalRateEmp;

    /** 列名: medical_rate_cmp — 医疗保险-公司比例(%) */
    @TableField("medical_rate_cmp")
    private BigDecimal medicalRateCmp;

    /** 列名: unemployment_rate_emp — 失业保险-个人比例(%) */
    @TableField("unemployment_rate_emp")
    private BigDecimal unemploymentRateEmp;

    /** 列名: unemployment_rate_cmp — 失业保险-公司比例(%) */
    @TableField("unemployment_rate_cmp")
    private BigDecimal unemploymentRateCmp;

    /** 列名: injury_rate_cmp — 工伤保险-公司比例(%) */
    @TableField("injury_rate_cmp")
    private BigDecimal injuryRateCmp;

    /** 列名: maternity_rate_cmp — 生育保险-公司比例(%) */
    @TableField("maternity_rate_cmp")
    private BigDecimal maternityRateCmp;

    /** 列名: housing_rate_emp — 住房公积金-个人比例(%) */
    @TableField("housing_rate_emp")
    private BigDecimal housingRateEmp;

    /** 列名: housing_rate_cmp — 住房公积金-公司比例(%) */
    @TableField("housing_rate_cmp")
    private BigDecimal housingRateCmp;

    /** 列名: effective_date — 生效日期 */
    @TableField("effective_date")
    private LocalDate effectiveDate;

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