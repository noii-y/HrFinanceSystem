package com.noy.hr.finance.organization.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("org_employee")
@Data
public class OrgEmployee {
    /** 列名: id — 主键ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 列名: company_id — 所属公司ID */
    @TableField("company_id")
    private Long companyId;

    /** 列名: dept_id — 所属部门ID */
    @TableField("dept_id")
    private Long deptId;

    /** 列名: employee_no — 员工工号（唯一） */
    @TableField("employee_no")
    private String employeeNo;

    /** 列名: name — 员工姓名 */
    @TableField("name")
    private String name;

    /** 列名: gender — 性别：0-未知；1-男；2-女 */
    @TableField("gender")
    private Integer gender;

    /** 列名: mobile — 手机号 */
    @TableField("mobile")
    private String mobile;

    /** 列名: email — 邮箱 */
    @TableField("email")
    private String email;

    /** 列名: id_card_no — 身份证号/证件号 */
    @TableField("id_card_no")
    private String idCardNo;

    /** 列名: birth_date — 出生日期 */
    @TableField("birth_date")
    private LocalDate birthDate;

    /** 列名: position_title — 岗位/职级名称 */
    @TableField("position_title")
    private String positionTitle;

    /** 列名: employment_type — 用工类型：1-全职；2-兼职；3-外包/实习 */
    @TableField("employment_type")
    private Integer employmentType;

    /** 列名: hire_date — 入职日期 */
    @TableField("hire_date")
    private LocalDate hireDate;

    /** 列名: status — 在职状态：0-离职；1-在职；2-试用 */
    @TableField("status")
    private Integer status;

    /** 列名: contract_id — 当前主合同ID（可空） */
    @TableField("contract_id")
    private Long contractId;

    /** 列名: created_at — 创建时间 */
    @TableField("created_at")
    private LocalDateTime createdAt;

    /** 列名: updated_at — 更新时间 */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}