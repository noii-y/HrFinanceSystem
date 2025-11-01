package com.noy.hr.finance.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("finance_voucher")
@Data
public class FinanceVoucher {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: voucher_no — 凭证编号 */
    @TableField("voucher_no")
    private String voucherNo;

    /** 列名: voucher_date — 凭证日期 */
    @TableField("voucher_date")
    private LocalDate voucherDate;

    /** 列名: period — 会计期间（YYYY-MM） */
    @TableField("period")
    private String period;

    /** 列名: source_scene — 来源业务场景 */
    @TableField("source_scene")
    private String sourceScene;

    /** 列名: total_debit — 借方合计 */
    @TableField("total_debit")
    private BigDecimal totalDebit;

    /** 列名: total_credit — 贷方合计 */
    @TableField("total_credit")
    private BigDecimal totalCredit;

    /** 列名: status — 状态：0-草稿；1-审核；2-过账；3-作废 */
    @TableField("status")
    private Integer status;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}