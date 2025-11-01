package com.noy.hr.finance.social.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("social_statement")
@Data
public class SocialStatement {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: period — 申报/对账期间（YYYY-MM） */
    @TableField("period")
    private String period;

    /** 列名: total_emp_count — 参保人员总数 */
    @TableField("total_emp_count")
    private Integer totalEmpCount;

    /** 列名: emp_contrib_amount — 个人缴纳合计金额 */
    @TableField("emp_contrib_amount")
    private BigDecimal empContribAmount;

    /** 列名: cmp_contrib_amount — 公司缴纳合计金额 */
    @TableField("cmp_contrib_amount")
    private BigDecimal cmpContribAmount;

    /** 列名: housing_amount — 住房公积金缴纳金额 */
    @TableField("housing_amount")
    private BigDecimal housingAmount;

    /** 列名: status — 状态：0-初始化；1-对账生成；2-已申报；3-已缴纳；4-失败 */
    @TableField("status")
    private Integer status;

    /** 列名: file_ref — 申报/回单文件引用 */
    @TableField("file_ref")
    private String fileRef;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}