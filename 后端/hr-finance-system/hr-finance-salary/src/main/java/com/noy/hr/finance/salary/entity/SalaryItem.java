package com.noy.hr.finance.salary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@TableName("salary_item")
@Data
public class SalaryItem {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: scheme_id — 所属薪资方案ID */
    @TableField("scheme_id")
    private Long schemeId;

    /** 列名: item_code — 薪资项编码 */
    @TableField("item_code")
    private String itemCode;

    /** 列名: name — 薪资项名称 */
    @TableField("name")
    private String name;

    /** 列名: item_type — 薪资项类型：1-应发；2-扣减；3-税额；4-福利 */
    @TableField("item_type")
    private Integer itemType;

    /** 列名: calc_formula — 计算公式（表达式占位） */
    @TableField("calc_formula")
    private String calcFormula;

    /** 列名: is_taxable — 是否计入税前：0-否；1-是 */
    @TableField("is_taxable")
    private Integer isTaxable;

    /** 列名: is_social_base — 是否计入社保基数：0-否；1-是 */
    @TableField("is_social_base")
    private Integer isSocialBase;

    /** 列名: is_visible — 是否对员工可见：0-否；1-是 */
    @TableField("is_visible")
    private Integer isVisible;

    /** 列名: precision_scale — 保留小数位数 */
    @TableField("precision_scale")
    private Integer precisionScale;

    /** 列名: sort_order — 排序序号 */
    @TableField("sort_order")
    private Integer sortOrder;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}