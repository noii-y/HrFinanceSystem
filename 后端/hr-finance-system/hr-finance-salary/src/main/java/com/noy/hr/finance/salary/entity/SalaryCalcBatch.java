package com.noy.hr.finance.salary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("salary_calc_batch")
@Data
public class SalaryCalcBatch {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: group_id — 薪资组ID */
    @TableField("group_id")
    private Long groupId;

    /** 列名: period — 核算期间（YYYY-MM） */
    @TableField("period")
    private String period;

    /** 列名: status — 批次状态：0-初始化；1-计算中；2-已完成；3-失败；4-已发放 */
    @TableField("status")
    private Integer status;

    /** 列名: trigger_type — 触发类型：1-人工；2-定时 */
    @TableField("trigger_type")
    private Integer triggerType;

    /** 列名: total_employees — 参与核算员工总数 */
    @TableField("total_employees")
    private Integer totalEmployees;

    /** 列名: remark — 备注/失败原因 */
    @TableField("remark")
    private String remark;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}