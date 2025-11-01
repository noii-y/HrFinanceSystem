/* 合并SQL：组织/薪酬/社保/财务/权限 */
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS=0;

-- 指定数据库（注意：数据库名包含短横线，需使用反引号）
CREATE DATABASE IF NOT EXISTS `hr-finance-system` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `hr-finance-system`;

-- ===================================================================
-- 结构重置：为避免历史表结构不一致，先删除后重建
-- 顺序：先子表后父表（已关闭外键检查）
-- ===================================================================

-- 权限系统
DROP TABLE IF EXISTS `sys_role_menu`;
DROP TABLE IF EXISTS `sys_user_role`;
DROP TABLE IF EXISTS `sys_menu`;
DROP TABLE IF EXISTS `sys_role`;
DROP TABLE IF EXISTS `sys_user`;
DROP TABLE IF EXISTS `sys_data_permission`;

-- 财务中心
DROP TABLE IF EXISTS `finance_voucher_entry`;
DROP TABLE IF EXISTS `finance_voucher`;
DROP TABLE IF EXISTS `finance_voucher_template`;
DROP TABLE IF EXISTS `finance_cost_allocation`;
DROP TABLE IF EXISTS `finance_account`;

-- 薪酬中心
DROP TABLE IF EXISTS `salary_result`;
DROP TABLE IF EXISTS `salary_calc_batch`;
DROP TABLE IF EXISTS `salary_group`;
DROP TABLE IF EXISTS `salary_item`;
DROP TABLE IF EXISTS `salary_scheme`;

-- 社保中心
DROP TABLE IF EXISTS `social_statement`;
DROP TABLE IF EXISTS `social_employee_insurance`;
DROP TABLE IF EXISTS `social_insurance_scheme`;

-- 组织中心
DROP TABLE IF EXISTS `org_contract`;
DROP TABLE IF EXISTS `org_employee`;
DROP TABLE IF EXISTS `org_department`;
DROP TABLE IF EXISTS `org_company`;

-- ===== 组织中心 =====

-- 组织中心核心表结构（MySQL 8，InnoDB，utf8mb4）
-- 所有字段均包含中文注释以说明用途

CREATE TABLE IF NOT EXISTS `org_company` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_code` VARCHAR(64) NOT NULL COMMENT '公司编码（唯一标识）',
  `name` VARCHAR(128) NOT NULL COMMENT '公司全称',
  `short_name` VARCHAR(64) NULL COMMENT '公司简称',
  `parent_id` BIGINT UNSIGNED NULL COMMENT '母公司ID（集团层级）',
  `tax_region_code` VARCHAR(32) NULL COMMENT '税区编码（适用税制区域）',
  `currency_code` VARCHAR(16) NULL COMMENT '默认币种代码（如 CNY、USD）',
  `legal_person` VARCHAR(64) NULL COMMENT '法定代表人',
  `established_date` DATE NULL COMMENT '成立日期',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `remark` VARCHAR(255) NULL COMMENT '备注',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_code` (`company_code`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公司表（支持集团与多税区、多币种）';

CREATE TABLE IF NOT EXISTS `org_department` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `dept_code` VARCHAR(64) NOT NULL COMMENT '部门编码',
  `name` VARCHAR(128) NOT NULL COMMENT '部门名称',
  `parent_id` BIGINT UNSIGNED NULL COMMENT '上级部门ID',
  `leader_employee_id` BIGINT UNSIGNED NULL COMMENT '部门负责人员工ID',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_dept_code` (`company_id`, `dept_code`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门表（支持公司内层级组织）';

CREATE TABLE IF NOT EXISTS `org_employee` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `dept_id` BIGINT UNSIGNED NULL COMMENT '所属部门ID',
  `employee_no` VARCHAR(64) NOT NULL COMMENT '员工工号（唯一）',
  `name` VARCHAR(64) NOT NULL COMMENT '员工姓名',
  `gender` TINYINT NOT NULL DEFAULT 0 COMMENT '性别：0-未知；1-男；2-女',
  `mobile` VARCHAR(20) NULL COMMENT '手机号',
  `email` VARCHAR(128) NULL COMMENT '邮箱',
  `id_card_no` VARCHAR(32) NULL COMMENT '身份证号/证件号',
  `birth_date` DATE NULL COMMENT '出生日期',
  `position_title` VARCHAR(64) NULL COMMENT '岗位/职级名称',
  `employment_type` TINYINT NOT NULL DEFAULT 1 COMMENT '用工类型：1-全职；2-兼职；3-外包/实习',
  `hire_date` DATE NULL COMMENT '入职日期',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '在职状态：0-离职；1-在职；2-试用',
  `contract_id` BIGINT UNSIGNED NULL COMMENT '当前主合同ID（可空）',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_employee_no` (`employee_no`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_dept_id` (`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工表（含基本人事信息与状态）';

CREATE TABLE IF NOT EXISTS `org_contract` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `employee_id` BIGINT UNSIGNED NOT NULL COMMENT '员工ID',
  `contract_no` VARCHAR(64) NOT NULL COMMENT '合同编号',
  `contract_type` TINYINT NOT NULL DEFAULT 1 COMMENT '合同类型：1-固定期限；2-无固定期限；3-劳务/实习',
  `sign_date` DATE NULL COMMENT '签订日期',
  `start_date` DATE NULL COMMENT '生效开始日期',
  `end_date` DATE NULL COMMENT '生效结束日期',
  `probation_months` TINYINT NULL COMMENT '试用期（月）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '合同状态：0-终止；1-生效；2-到期',
  `file_ref` VARCHAR(128) NULL COMMENT '合同文件引用（文件系统ID或路径）',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_contract_no` (`contract_no`),
  KEY `idx_employee_id` (`employee_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工合同表（类型、期限与文件引用）';

-- ===== 薪酬中心 =====

-- 薪酬中心核心表结构（MySQL 8，InnoDB，utf8mb4）
-- 所有字段均包含中文注释以说明用途

CREATE TABLE IF NOT EXISTS `salary_scheme` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `scheme_code` VARCHAR(64) NOT NULL COMMENT '薪资方案编码',
  `name` VARCHAR(128) NOT NULL COMMENT '薪资方案名称',
  `effective_date` DATE NULL COMMENT '生效日期',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `description` VARCHAR(255) NULL COMMENT '方案说明',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_scheme_code` (`company_id`, `scheme_code`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='薪资方案表（包含生效与启用状态）';

CREATE TABLE IF NOT EXISTS `salary_item` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `scheme_id` BIGINT UNSIGNED NOT NULL COMMENT '所属薪资方案ID',
  `item_code` VARCHAR(64) NOT NULL COMMENT '薪资项编码',
  `name` VARCHAR(128) NOT NULL COMMENT '薪资项名称',
  `item_type` TINYINT NOT NULL DEFAULT 1 COMMENT '薪资项类型：1-应发；2-扣减；3-税额；4-福利',
  `calc_formula` VARCHAR(512) NULL COMMENT '计算公式（表达式占位）',
  `is_taxable` TINYINT NOT NULL DEFAULT 1 COMMENT '是否计入税前：0-否；1-是',
  `is_social_base` TINYINT NOT NULL DEFAULT 0 COMMENT '是否计入社保基数：0-否；1-是',
  `is_visible` TINYINT NOT NULL DEFAULT 1 COMMENT '是否对员工可见：0-否；1-是',
  `precision_scale` TINYINT NOT NULL DEFAULT 2 COMMENT '保留小数位数',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序序号',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_scheme_item_code` (`scheme_id`, `item_code`),
  KEY `idx_scheme_id` (`scheme_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='薪资项定义（应发/扣减/税额/福利）';

CREATE TABLE IF NOT EXISTS `salary_group` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `group_code` VARCHAR(64) NOT NULL COMMENT '薪资组编码',
  `name` VARCHAR(128) NOT NULL COMMENT '薪资组名称',
  `scheme_id` BIGINT UNSIGNED NOT NULL COMMENT '关联薪资方案ID',
  `dept_id` BIGINT UNSIGNED NULL COMMENT '适用部门ID（可空）',
  `cycle` TINYINT NOT NULL DEFAULT 1 COMMENT '核算周期：1-月度；2-季度；3-年度',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_group_code` (`company_id`, `group_code`),
  KEY `idx_scheme_id` (`scheme_id`),
  KEY `idx_dept_id` (`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='薪资组（挂接方案与部门/人群）';

CREATE TABLE IF NOT EXISTS `salary_calc_batch` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `group_id` BIGINT UNSIGNED NOT NULL COMMENT '薪资组ID',
  `period` VARCHAR(7) NOT NULL COMMENT '核算期间（YYYY-MM）',
  `status` TINYINT NOT NULL DEFAULT 0 COMMENT '批次状态：0-初始化；1-计算中；2-已完成；3-失败；4-已发放',
  `trigger_type` TINYINT NOT NULL DEFAULT 1 COMMENT '触发类型：1-人工；2-定时',
  `total_employees` INT NOT NULL DEFAULT 0 COMMENT '参与核算员工总数',
  `remark` VARCHAR(255) NULL COMMENT '备注/失败原因',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_group_period` (`group_id`, `period`),
  KEY `idx_group_id` (`group_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='薪资核算批次（期间与状态）';

CREATE TABLE IF NOT EXISTS `salary_result` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `batch_id` BIGINT UNSIGNED NOT NULL COMMENT '核算批次ID',
  `employee_id` BIGINT UNSIGNED NOT NULL COMMENT '员工ID',
  `gross_amount` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '应发金额',
  `net_amount` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '实发金额',
  `tax_amount` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '个税金额',
  `social_amount` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '社保公积金合计',
  `details_json` JSON NULL COMMENT '明细项JSON（各薪资项结果）',
  `issued` TINYINT NOT NULL DEFAULT 0 COMMENT '是否已发放：0-否；1-是',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_batch_employee` (`batch_id`, `employee_id`),
  KEY `idx_batch_id` (`batch_id`),
  KEY `idx_employee_id` (`employee_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='薪资结果（员工在批次中的核算结果）';

-- ===== 社保中心 =====

-- 社保中心核心表结构（MySQL 8，InnoDB，utf8mb4）
-- 所有字段均包含中文注释以说明用途

CREATE TABLE IF NOT EXISTS `social_insurance_scheme` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `scheme_code` VARCHAR(64) NOT NULL COMMENT '社保方案编码',
  `name` VARCHAR(128) NOT NULL COMMENT '社保方案名称',
  `region_code` VARCHAR(32) NOT NULL COMMENT '参保地编码（城市/地区代码）',
  `base_lower` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '社保基数下限',
  `base_upper` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '社保基数上限',
  `pension_rate_emp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '养老保险-个人比例(%)',
  `pension_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '养老保险-公司比例(%)',
  `medical_rate_emp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '医疗保险-个人比例(%)',
  `medical_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '医疗保险-公司比例(%)',
  `unemployment_rate_emp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '失业保险-个人比例(%)',
  `unemployment_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '失业保险-公司比例(%)',
  `injury_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '工伤保险-公司比例(%)',
  `maternity_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '生育保险-公司比例(%)',
  `housing_rate_emp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '住房公积金-个人比例(%)',
  `housing_rate_cmp` DECIMAL(5,2) NOT NULL DEFAULT 0 COMMENT '住房公积金-公司比例(%)',
  `effective_date` DATE NULL COMMENT '生效日期',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_scheme_code` (`company_id`, `scheme_code`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_region_code` (`region_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社保方案表（各险种比例与基数上下限）';

CREATE TABLE IF NOT EXISTS `social_employee_insurance` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `employee_id` BIGINT UNSIGNED NOT NULL COMMENT '员工ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `scheme_id` BIGINT UNSIGNED NOT NULL COMMENT '参保方案ID',
  `start_month` VARCHAR(7) NOT NULL COMMENT '参保开始月份（YYYY-MM）',
  `end_month` VARCHAR(7) NULL COMMENT '参保结束月份（YYYY-MM，可空）',
  `base_amount` DECIMAL(12,2) NOT NULL DEFAULT 0 COMMENT '个人参保基数',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '参保状态：0-停保；1-在保；2-暂停',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_employee_scheme_period` (`employee_id`, `scheme_id`, `start_month`),
  KEY `idx_employee_id` (`employee_id`),
  KEY `idx_scheme_id` (`scheme_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工社保参保档案表';

CREATE TABLE IF NOT EXISTS `social_statement` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `period` VARCHAR(7) NOT NULL COMMENT '申报/对账期间（YYYY-MM）',
  `total_emp_count` INT NOT NULL DEFAULT 0 COMMENT '参保人员总数',
  `emp_contrib_amount` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '个人缴纳合计金额',
  `cmp_contrib_amount` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '公司缴纳合计金额',
  `housing_amount` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '住房公积金缴纳金额',
  `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态：0-初始化；1-对账生成；2-已申报；3-已缴纳；4-失败',
  `file_ref` VARCHAR(128) NULL COMMENT '申报/回单文件引用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_period` (`company_id`, `period`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社保对账/申报单表（期间汇总与文件引用）';

-- ===== 财务中心 =====

-- 财务中心核心表结构（MySQL 8，InnoDB，utf8mb4）
-- 所有字段均包含中文注释以说明用途

CREATE TABLE IF NOT EXISTS `finance_account` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `account_code` VARCHAR(64) NOT NULL COMMENT '会计科目编码',
  `name` VARCHAR(128) NOT NULL COMMENT '会计科目名称',
  `parent_id` BIGINT UNSIGNED NULL COMMENT '上级科目ID（科目层级）',
  `level_no` INT NOT NULL DEFAULT 1 COMMENT '科目级次',
  `balance_direction` TINYINT NOT NULL DEFAULT 1 COMMENT '余额方向：1-借；2-贷',
  `currency_code` VARCHAR(16) NULL COMMENT '默认币种代码',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_account_code` (`company_id`, `account_code`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会计科目表（支持层级与币种）';

CREATE TABLE IF NOT EXISTS `finance_voucher_template` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `template_code` VARCHAR(64) NOT NULL COMMENT '凭证模板编码',
  `name` VARCHAR(128) NOT NULL COMMENT '模板名称',
  `scene` VARCHAR(64) NOT NULL COMMENT '业务场景（如：薪资发放、社保缴纳）',
  `rules_json` JSON NULL COMMENT '分录规则JSON（条件与科目配置）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_template_code` (`company_id`, `template_code`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='凭证模板表（分录规则与场景绑定）';

CREATE TABLE IF NOT EXISTS `finance_voucher` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `voucher_no` VARCHAR(64) NOT NULL COMMENT '凭证编号',
  `voucher_date` DATE NOT NULL COMMENT '凭证日期',
  `period` VARCHAR(7) NOT NULL COMMENT '会计期间（YYYY-MM）',
  `source_scene` VARCHAR(64) NULL COMMENT '来源业务场景',
  `total_debit` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '借方合计',
  `total_credit` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '贷方合计',
  `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态：0-草稿；1-审核；2-过账；3-作废',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_voucher_no` (`company_id`, `voucher_no`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_period` (`period`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='记账凭证表（含状态与期间）';

CREATE TABLE IF NOT EXISTS `finance_voucher_entry` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `voucher_id` BIGINT UNSIGNED NOT NULL COMMENT '凭证ID',
  `entry_no` INT NOT NULL COMMENT '分录序号',
  `account_id` BIGINT UNSIGNED NOT NULL COMMENT '会计科目ID',
  `debit_amount` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '借方金额',
  `credit_amount` DECIMAL(14,2) NOT NULL DEFAULT 0 COMMENT '贷方金额',
  `summary` VARCHAR(255) NULL COMMENT '分录摘要',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_voucher_entry_no` (`voucher_id`, `entry_no`),
  KEY `idx_voucher_id` (`voucher_id`),
  KEY `idx_account_id` (`account_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='凭证分录表（对应科目借贷金额）';

CREATE TABLE IF NOT EXISTS `finance_cost_allocation` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `company_id` BIGINT UNSIGNED NOT NULL COMMENT '所属公司ID',
  `allocation_code` VARCHAR(64) NOT NULL COMMENT '费用分摊方案编码',
  `name` VARCHAR(128) NOT NULL COMMENT '方案名称',
  `method` TINYINT NOT NULL DEFAULT 1 COMMENT '分摊方法：1-按人数；2-按工资；3-按比例自定义',
  `rules_json` JSON NULL COMMENT '分摊规则JSON（部门/项目/比例）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_allocation_code` (`company_id`, `allocation_code`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='费用分摊方案表（用于生成凭证分摊）';

-- ===== 权限中心 =====

-- 权限中心核心表结构（MySQL 8，InnoDB，utf8mb4）
-- 所有字段均包含中文注释以说明用途

CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `username` VARCHAR(64) NOT NULL COMMENT '用户名（登录名）',
  `password_hash` VARCHAR(128) NOT NULL COMMENT '密码哈希（加盐）',
  `real_name` VARCHAR(64) NULL COMMENT '用户真实姓名',
  `email` VARCHAR(128) NULL COMMENT '邮箱',
  `mobile` VARCHAR(20) NULL COMMENT '手机号',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '用户状态：0-禁用；1-启用；2-锁定',
  `last_login_at` DATETIME NULL COMMENT '最近登录时间',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_username` (`tenant_id`, `username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表（多租户）';

CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `role_code` VARCHAR(64) NOT NULL COMMENT '角色编码',
  `name` VARCHAR(64) NOT NULL COMMENT '角色名称',
  `description` VARCHAR(255) NULL COMMENT '角色说明',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_role_code` (`tenant_id`, `role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色表（多租户）';

CREATE TABLE IF NOT EXISTS `sys_menu` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `menu_code` VARCHAR(64) NOT NULL COMMENT '菜单/资源编码',
  `name` VARCHAR(128) NOT NULL COMMENT '菜单名称/资源名称',
  `type` TINYINT NOT NULL DEFAULT 1 COMMENT '类型：1-菜单；2-按钮；3-接口',
  `parent_id` BIGINT UNSIGNED NULL COMMENT '父菜单ID',
  `path` VARCHAR(255) NULL COMMENT '前端路由/后端接口路径',
  `method` VARCHAR(16) NULL COMMENT '接口方法（GET/POST/PUT/DELETE）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_menu_code` (`tenant_id`, `menu_code`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统菜单/资源表';

CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `user_id` BIGINT UNSIGNED NOT NULL COMMENT '用户ID',
  `role_id` BIGINT UNSIGNED NOT NULL COMMENT '角色ID',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_user_role` (`tenant_id`, `user_id`, `role_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户与角色关系表';

CREATE TABLE IF NOT EXISTS `sys_role_menu` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `role_id` BIGINT UNSIGNED NOT NULL COMMENT '角色ID',
  `menu_id` BIGINT UNSIGNED NOT NULL COMMENT '菜单/资源ID',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_role_menu` (`tenant_id`, `role_id`, `menu_id`),
  KEY `idx_role_id` (`role_id`),
  KEY `idx_menu_id` (`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色与菜单/资源关系表';

CREATE TABLE IF NOT EXISTS `sys_data_permission` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `tenant_id` BIGINT UNSIGNED NOT NULL COMMENT '租户ID/公司ID',
  `name` VARCHAR(128) NOT NULL COMMENT '数据权限名称',
  `scope_type` TINYINT NOT NULL DEFAULT 1 COMMENT '范围类型：1-本人；2-本部门；3-本部门及下级；4-自定义',
  `scope_rules_json` JSON NULL COMMENT '自定义范围规则JSON（部门/员工/组织单元）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-停用；1-启用',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_tenant_id` (`tenant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数据权限策略表（范围与自定义规则）';

SET FOREIGN_KEY_CHECKS=1;
