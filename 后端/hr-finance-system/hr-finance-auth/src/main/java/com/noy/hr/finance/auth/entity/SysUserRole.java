package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_user_role")
@Data
public class SysUserRole {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: user_id — 用户ID */
    @TableField("user_id")
    private Long userId;

    /** 列名: role_id — 角色ID */
    @TableField("role_id")
    private Long roleId;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;
}