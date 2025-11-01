package com.noy.hr.finance.organization.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("org_contract")
@Data
public class OrgContract {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: employee_id — 员工ID */
    @TableField("employee_id")
    private Long employeeId;

    /** 列名: contract_no — 合同编号 */
    @TableField("contract_no")
    private String contractNo;

    /** 列名: contract_type — 合同类型：1-固定期限；2-无固定期限；3-劳务/实习 */
    @TableField("contract_type")
    private Integer contractType;

    /** 列名: sign_date — 签订日期 */
    @TableField("sign_date")
    private LocalDate signDate;

    /** 列名: start_date — 生效开始日期 */
    @TableField("start_date")
    private LocalDate startDate;

    /** 列名: end_date — 生效结束日期 */
    @TableField("end_date")
    private LocalDate endDate;

    /** 列名: probation_months — 试用期（月） */
    @TableField("probation_months")
    private Integer probationMonths;

    /** 列名: status — 合同状态：0-终止；1-生效；2-到期 */
    @TableField("status")
    private Integer status;

    /** 列名: file_ref — 合同文件引用（文件系统ID或路径） */
    @TableField("file_ref")
    private String fileRef;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}