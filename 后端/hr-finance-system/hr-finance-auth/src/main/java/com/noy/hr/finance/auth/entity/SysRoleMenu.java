package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_role_menu")
@Data
public class SysRoleMenu {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: role_id — 角色ID */
    @TableField("role_id")
    private Long roleId;

    /** 列名: menu_id — 菜单/资源ID */
    @TableField("menu_id")
    private Long menuId;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;
}