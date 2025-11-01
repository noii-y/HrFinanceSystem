package com.noy.hr.finance.finance.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("finance_cost_allocation")
@Data
public class FinanceCostAllocation {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: allocation_code — 费用分摊方案编码 */
    @TableField("allocation_code")
    private String allocationCode;

    /** 列名: name — 方案名称 */
    @TableField("name")
    private String name;

    /** 列名: method — 分摊方法：1-按人数；2-按工资；3-按比例自定义 */
    @TableField("method")
    private Integer method;

    /** 列名: rules_json — 分摊规则JSON（部门/项目/比例） */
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