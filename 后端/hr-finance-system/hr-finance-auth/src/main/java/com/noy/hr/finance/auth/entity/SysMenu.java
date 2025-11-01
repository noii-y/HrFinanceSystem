package com.noy.hr.finance.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("sys_menu")
@Data
public class SysMenu {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: tenant_id — 租户ID/公司ID */
    @TableField("tenant_id")
    private Long tenantId;

    /** 列名: menu_code — 菜单/资源编码 */
    @TableField("menu_code")
    private String menuCode;

    /** 列名: name — 菜单名称/资源名称 */
    @TableField("name")
    private String name;

    /** 列名: type — 类型：1-菜单；2-按钮；3-接口 */
    @TableField("type")
    private Integer type;

    /** 列名: parent_id — 父菜单ID */
    @TableField("parent_id")
    private Long parentId;

    /** 列名: path — 前端路由/后端接口路径 */
    @TableField("path")
    private String path;

    /** 列名: method — 接口方法（GET/POST/PUT/DELETE） */
    @TableField("method")
    private String method;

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