package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_data_permission")
@Data
public class SysDataPermission {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: name — 数据权限名称 */
    @TableField("name")
    private String name;

    /** 列名: scope_type — 范围类型：1-本人；2-本部门；3-本部门及下级；4-自定义 */
    @TableField("scope_type")
    private Integer scopeType;

    /** 列名: scope_rules_json — 自定义范围规则JSON（部门/员工/组织单元） */
    @TableField("scope_rules_json")
    private String scopeRulesJson;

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