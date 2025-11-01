package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_user")
@Data
public class SysUser {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: username — 用户名（登录名） */
    @TableField("username")
    private String username;

    /** 列名: password_hash — 密码哈希（加盐） */
    @TableField("password_hash")
    private String passwordHash;

    /** 列名: real_name — 用户真实姓名 */
    @TableField("real_name")
    private String realName;

    /** 列名: email — 邮箱 */
    @TableField("email")
    private String email;

    /** 列名: mobile — 手机号 */
    @TableField("mobile")
    private String mobile;

    /** 列名: status — 用户状态：0-禁用；1-启用；2-锁定 */
    @TableField("status")
    private Integer status;

    /** 列名: last_login_at — 最近登录时间 */
    @TableField("last_login_at")
    private LocalDateTime lastLoginAt;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}