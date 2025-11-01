package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_role")
@Data
public class SysRole {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: role_code — 角色编码 */
    @TableField("role_code")
    private String roleCode;

    /** 列名: name — 角色名称 */
    @TableField("name")
    private String name;

    /** 列名: description — 角色说明 */
    @TableField("description")
    private String description;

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