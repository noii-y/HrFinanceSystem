/* 测试数据脚本：组织/薪资/社保/财务基础数据
   目标库：`hr-finance-system`
   使用方式（Windows PowerShell）：
   1) 确保本机 MySQL 已启动，并存在 root/123456 账户
   2) 执行：mysql -h localhost -P 3306 -uroot -p123456 hr-finance-system < "资源/seed.sample.data.sql"
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS=0;
USE `hr-finance-system`;

-- ===== 组织基础 =====
INSERT INTO `org_company` (`id`,`company_code`,`name`,`short_name`,`status`,`created_at`,`updated_at`)
VALUES (1,'C0001','示例公司股份有限公司','示例公司',1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`updated_at`=NOW();

INSERT INTO `org_department` (`id`,`company_id`,`dept_code`,`name`,`parent_id`,`status`,`created_at`,`updated_at`)
VALUES (1,1,'D001','人力资源部',NULL,1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`updated_at`=NOW();

INSERT INTO `org_employee` (`id`,`company_id`,`dept_id`,`employee_no`,`name`,`gender`,`hire_date`,`status`,`created_at`,`updated_at`)
VALUES (1,1,1,'E0001','张三',1,'2024-01-01',1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`dept_id`=VALUES(`dept_id`),`updated_at`=NOW();

-- ===== 薪资中心 =====
INSERT INTO `salary_scheme` (`id`,`company_id`,`scheme_code`,`name`,`effective_date`,`status`,`description`,`created_at`,`updated_at`)
VALUES (1,1,'SAL001','默认薪资方案','2024-01-01',1,'示例方案',NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`description`=VALUES(`description`),`updated_at`=NOW();

INSERT INTO `salary_item` (`id`,`scheme_id`,`item_code`,`name`,`item_type`,`calc_formula`,`is_taxable`,`is_social_base`,`is_visible`,`precision_scale`,`sort_order`,`created_at`,`updated_at`)
VALUES 
  (1,1,'BASIC','基本工资',1,NULL,1,1,1,2,10,NOW(),NOW()),
  (2,1,'BONUS','绩效奖金',1,NULL,1,0,1,2,20,NOW(),NOW()),
  (3,1,'TAX','个税',3,NULL,0,0,1,2,90,NOW(),NOW()),
  (4,1,'SOCIAL','社保扣款',2,NULL,0,1,1,2,80,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`item_type`=VALUES(`item_type`),`updated_at`=NOW();

INSERT INTO `salary_group` (`id`,`company_id`,`group_code`,`name`,`scheme_id`,`dept_id`,`cycle`,`status`,`created_at`,`updated_at`)
VALUES (1,1,'G001','研发薪资组',1,1,1,1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`scheme_id`=VALUES(`scheme_id`),`updated_at`=NOW();

INSERT INTO `salary_calc_batch` (`id`,`group_id`,`period`,`status`,`trigger_type`,`total_employees`,`remark`,`created_at`,`updated_at`)
VALUES (1,1,'2025-01',2,1,1,'示例批次',NOW(),NOW())
ON DUPLICATE KEY UPDATE `status`=VALUES(`status`),`total_employees`=VALUES(`total_employees`),`updated_at`=NOW();

INSERT INTO `salary_result` (`id`,`batch_id`,`employee_id`,`gross_amount`,`net_amount`,`tax_amount`,`social_amount`,`details_json`,`issued`,`created_at`,`updated_at`)
VALUES (1,1,1,10000.00,7500.00,500.00,2000.00,'{"BASIC":8000,"BONUS":2000,"TAX":500,"SOCIAL":2000}',0,NOW(),NOW())
ON DUPLICATE KEY UPDATE `gross_amount`=VALUES(`gross_amount`),`net_amount`=VALUES(`net_amount`),`updated_at`=NOW();

-- ===== 社保中心 =====
INSERT INTO `social_insurance_scheme` (`id`,`company_id`,`scheme_code`,`name`,`region_code`,`base_lower`,`base_upper`,
  `pension_rate_emp`,`pension_rate_cmp`,`medical_rate_emp`,`medical_rate_cmp`,`unemployment_rate_emp`,`unemployment_rate_cmp`,
  `injury_rate_cmp`,`maternity_rate_cmp`,`housing_rate_emp`,`housing_rate_cmp`,`effective_date`,`status`,`created_at`,`updated_at`)
VALUES (1,1,'SIS001','默认社保方案','310000',5000.00,30000.00,8.00,16.00,2.00,10.00,0.50,0.50,0.50,0.80,7.00,7.00,'2024-01-01',1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`region_code`=VALUES(`region_code`),`updated_at`=NOW();

INSERT INTO `social_employee_insurance` (`id`,`employee_id`,`company_id`,`scheme_id`,`start_month`,`end_month`,`base_amount`,`status`,`created_at`,`updated_at`)
VALUES (1,1,1,1,'2025-01',NULL,8000.00,1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `base_amount`=VALUES(`base_amount`),`status`=VALUES(`status`),`updated_at`=NOW();

INSERT INTO `social_statement` (`id`,`company_id`,`period`,`total_emp_count`,`emp_contrib_amount`,`cmp_contrib_amount`,`housing_amount`,`status`,`file_ref`,`created_at`,`updated_at`)
VALUES (1,1,'2025-01',1,800.00,1600.00,560.00,1,NULL,NOW(),NOW())
ON DUPLICATE KEY UPDATE `total_emp_count`=VALUES(`total_emp_count`),`status`=VALUES(`status`),`updated_at`=NOW();

-- ===== 财务中心 =====
INSERT INTO `finance_account` (`id`,`company_id`,`account_code`,`name`,`parent_id`,`level_no`,`balance_direction`,`currency_code`,`status`,`created_at`,`updated_at`)
VALUES 
  (1,1,'5001','工资',NULL,1,1,'CNY',1,NOW(),NOW()),
  (2,1,'2211','应付薪酬',NULL,1,2,'CNY',1,NOW(),NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`updated_at`=NOW();

INSERT INTO `finance_voucher_template` (`id`,`company_id`,`template_code`,`name`,`scene`,`rules_json`,`status`,`created_at`)
VALUES (1,1,'VT001','薪资发放','薪资发放','{"entries":[{"accountCode":"5001","debit":true},{"accountCode":"2211","credit":true}]}',1,NOW())
ON DUPLICATE KEY UPDATE `name`=VALUES(`name`),`scene`=VALUES(`scene`);

SET FOREIGN_KEY_CHECKS=1;