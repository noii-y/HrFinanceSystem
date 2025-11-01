package com.noy.hr.finance.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("finance_voucher_entry")
@Data
public class FinanceVoucherEntry {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: voucher_id — 凭证ID */
    @TableField("voucher_id")
    private Long voucherId;

    /** 列名: entry_no — 分录序号 */
    @TableField("entry_no")
    private Integer entryNo;

    /** 列名: account_id — 会计科目ID */
    @TableField("account_id")
    private Long accountId;

    /** 列名: debit_amount — 借方金额 */
    @TableField("debit_amount")
    private BigDecimal debitAmount;

    /** 列名: credit_amount — 贷方金额 */
    @TableField("credit_amount")
    private BigDecimal creditAmount;

    /** 列名: summary — 分录摘要 */
    @TableField("summary")
    private String summary;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}