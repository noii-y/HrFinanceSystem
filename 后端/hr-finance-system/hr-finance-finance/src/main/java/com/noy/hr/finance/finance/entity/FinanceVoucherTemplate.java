package com.noy.hr.finance.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("finance_voucher_template")
@Data
public class FinanceVoucherTemplate {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: template_code — 凭证模板编码 */
    @TableField("template_code")
    private String templateCode;

    /** 列名: name — 模板名称 */
    @TableField("name")
    private String name;

    /** 列名: scene — 业务场景（如：薪资发放、社保缴纳） */
    @TableField("scene")
    private String scene;

    /** 列名: rules_json — 分录规则JSON（条件与科目配置） */
    @TableField("rules_json")
    private String rulesJson;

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