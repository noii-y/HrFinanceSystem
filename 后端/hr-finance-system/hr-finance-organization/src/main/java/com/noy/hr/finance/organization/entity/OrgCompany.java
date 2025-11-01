package com.noy.hr.finance.organization.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("org_company")
@Data
public class OrgCompany {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_code — 公司编码（唯一标识） */
    @TableField("company_code")
    private String companyCode;

    /** 列名: name — 公司全称 */
    @TableField("name")
    private String name;

    /** 列名: short_name — 公司简称 */
    @TableField("short_name")
    private String shortName;

    /** 列名: parent_id — 母公司ID（集团层级） */
    @TableField("parent_id")
    private Long parentId;

    /** 列名: tax_region_code — 税区编码（适用税制区域） */
    @TableField("tax_region_code")
    private String taxRegionCode;

    /** 列名: currency_code — 默认币种代码（如 CNY、USD） */
    @TableField("currency_code")
    private String currencyCode;

    /** 列名: legal_person — 法定代表人 */
    @TableField("legal_person")
    private String legalPerson;

    /** 列名: established_date — 成立日期 */
    @TableField("established_date")
    private LocalDate establishedDate;

    /** 列名: status — 状态：0-停用；1-启用 */
    @TableField("status")
    private Integer status;

    /** 列名: remark — 备注 */
    @TableField("remark")
    private String remark;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}