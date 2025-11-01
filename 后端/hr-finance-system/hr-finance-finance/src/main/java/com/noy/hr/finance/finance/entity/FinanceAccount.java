package com.noy.hr.finance.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("finance_account")
@Data
public class FinanceAccount {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: account_code — 会计科目编码 */
    @TableField("account_code")
    private String accountCode;

    /** 列名: name — 会计科目名称 */
    @TableField("name")
    private String name;

    /** 列名: parent_id — 上级科目ID（科目层级） */
    @TableField("parent_id")
    private Long parentId;

    /** 列名: level_no — 科目级次 */
    @TableField("level_no")
    private Integer levelNo;

    /** 列名: balance_direction — 余额方向：1-借；2-贷 */
    @TableField("balance_direction")
    private Integer balanceDirection;

    /** 列名: currency_code — 默认币种代码 */
    @TableField("currency_code")
    private String currencyCode;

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