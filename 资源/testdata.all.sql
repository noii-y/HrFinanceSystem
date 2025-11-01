-- ===================================================================
-- HR财务系统 - 全量测试数据（重写版，严格对齐 schema）
-- 说明：避免列不一致与主键冲突，采用明确列清单与顺序化导入
-- ===================================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS=0;
USE `hr-finance-system`;

-- ===================================================================
-- 数据清理：按依赖顺序清空（先子表后父表）
-- ===================================================================

-- 权限
DELETE FROM `sys_role_menu`;
DELETE FROM `sys_user_role`;
DELETE FROM `sys_menu`;
DELETE FROM `sys_role`;
DELETE FROM `sys_user`;
DELETE FROM `sys_data_permission`;

-- 财务
DELETE FROM `finance_voucher_entry`;
DELETE FROM `finance_voucher`;
DELETE FROM `finance_voucher_template`;
DELETE FROM `finance_cost_allocation`;
DELETE FROM `finance_account`;

-- 薪资
DELETE FROM `salary_result`;
DELETE FROM `salary_calc_batch`;
DELETE FROM `salary_group`;
DELETE FROM `salary_item`;
DELETE FROM `salary_scheme`;

-- 社保
DELETE FROM `social_statement`;
DELETE FROM `social_employee_insurance`;
DELETE FROM `social_insurance_scheme`;

-- 组织
DELETE FROM `org_contract`;
DELETE FROM `org_employee`;
DELETE FROM `org_department`;
DELETE FROM `org_company`;

-- ===================================================================
-- 组织中心：公司、部门、员工、合同
-- ===================================================================

-- 公司
INSERT INTO `org_company` (
  `id`,`company_code`,`name`,`short_name`,`parent_id`,`tax_region_code`,`currency_code`,`legal_person`,`established_date`,`status`,`remark`
) VALUES
  (1,'GROUP001','华夏科技集团有限公司','华夏集团',NULL,'CN-BJ','CNY','张伟','2010-03-15',1,'集团总部'),
  (2,'COMP001','华夏科技（北京）有限公司','华夏北京',1,'CN-BJ','CNY','李明','2015-06-20',1,'北京分公司'),
  (3,'COMP002','华夏科技（上海）有限公司','华夏上海',1,'CN-SH','CNY','王芳','2018-09-10',1,'上海分公司'),
  (4,'COMP003','华夏科技（深圳）有限公司','华夏深圳',1,'CN-SZ','CNY','陈强','2020-01-08',1,'深圳分公司');

-- 部门（修正：北京子部门 company_id=2，parent_id 指向 4）
INSERT INTO `org_department` (
  `id`,`company_id`,`dept_code`,`name`,`parent_id`,`leader_employee_id`,`status`
) VALUES
  -- 集团
  (1,1,'GROUP-HR','集团人力资源部',NULL,NULL,1),
  (2,1,'GROUP-FIN','集团财务部',NULL,NULL,1),
  (3,1,'GROUP-IT','集团信息技术部',NULL,NULL,1),
  -- 北京公司
  (4,2,'BJ-TECH','技术研发部',NULL,NULL,1),
  (5,2,'BJ-SALES','销售部',NULL,NULL,1),
  (6,2,'BJ-HR','人力资源部',NULL,NULL,1),
  (7,2,'BJ-FIN','财务部',NULL,NULL,1),
  (8,2,'BJ-TECH-FE','前端开发组',4,NULL,1),
  (9,2,'BJ-TECH-BE','后端开发组',4,NULL,1),
  -- 上海公司
  (10,3,'SH-MARKET','市场部',NULL,NULL,1),
  (11,3,'SH-SALES','销售部',NULL,NULL,1),
  (12,3,'SH-HR','人力资源部',NULL,NULL,1),
  -- 深圳公司
  (13,4,'SZ-RD','研发中心',NULL,NULL,1),
  (14,4,'SZ-QA','质量保证部',NULL,NULL,1);

-- 员工
INSERT INTO `org_employee` (
  `id`,`company_id`,`dept_id`,`employee_no`,`name`,`gender`,`mobile`,`email`,`id_card_no`,`birth_date`,`position_title`,`employment_type`,`hire_date`,`status`,`contract_id`
) VALUES
  -- 集团总部
  (1,1,1,'GROUP001','张伟',1,'13800138001','zhangwei@huaxia.com','110101198001011234','1980-01-01','集团总裁',1,'2010-03-15',1,NULL),
  (2,1,1,'GROUP002','刘丽华',2,'13800138002','liulihua@huaxia.com','110101198205151234','1982-05-15','HR总监',1,'2010-04-01',1,NULL),
  (3,1,2,'GROUP003','王财务',1,'13800138003','wangcaiwu@huaxia.com','110101197912121234','1979-12-12','财务总监',1,'2010-05-01',1,NULL),
  -- 北京公司
  (4,2,4,'BJ001','李技术',1,'13800138004','lijishu@huaxia.com','110101199001011234','1990-01-01','技术总监',1,'2015-07-01',1,NULL),
  (5,2,8,'BJ002','前端小王',1,'13800138005','frontend@huaxia.com','110101199505051234','1995-05-05','前端工程师',1,'2020-03-01',1,NULL),
  (6,2,9,'BJ003','后端小李',2,'13800138006','backend@huaxia.com','110101199308081234','1993-08-08','后端工程师',1,'2019-06-15',1,NULL),
  (7,2,5,'BJ004','销售经理',1,'13800138007','sales@huaxia.com','110101198707071234','1987-07-07','销售经理',1,'2016-01-10',1,NULL),
  (8,2,6,'BJ005','HR专员',2,'13800138008','hr@huaxia.com','110101199202021234','1992-02-02','HR专员',1,'2018-09-01',1,NULL),
  -- 上海公司
  (9,3,10,'SH001','市场总监',2,'13800138009','market@huaxia.com','310101198506061234','1985-06-06','市场总监',1,'2018-10-01',1,NULL),
  (10,3,11,'SH002','销售代表',1,'13800138010','sales_sh@huaxia.com','310101199404041234','1994-04-04','销售代表',1,'2021-02-15',1,NULL),
  -- 深圳公司
  (11,4,13,'SZ001','研发经理',1,'13800138011','rd@huaxia.com','440301198803031234','1988-03-03','研发经理',1,'2020-02-01',1,NULL),
  (12,4,14,'SZ002','QA工程师',2,'13800138012','qa@huaxia.com','440301199109091234','1991-09-09','QA工程师',1,'2021-05-01',1,NULL),
  -- 试用/离职
  (13,2,8,'BJ006','实习生小张',1,'13800138013','intern@huaxia.com','110101200001011234','2000-01-01','前端实习生',3,'2024-11-01',2,NULL),
  (14,2,9,'BJ007','已离职员工',1,'13800138014','former@huaxia.com','110101199001011234','1990-01-01','后端工程师',1,'2018-01-01',0,NULL);

-- 合同
INSERT INTO `org_contract` (
  `id`,`employee_id`,`contract_no`,`contract_type`,`sign_date`,`start_date`,`end_date`,`probation_months`,`status`,`file_ref`
) VALUES
  (1,1,'CONTRACT-GROUP-001',2,'2010-03-15','2010-03-15',NULL,0,1,'/files/contracts/group_001.pdf'),
  (2,2,'CONTRACT-GROUP-002',2,'2010-04-01','2010-04-01',NULL,0,1,'/files/contracts/group_002.pdf'),
  (3,4,'CONTRACT-BJ-001',1,'2015-07-01','2015-07-01','2025-06-30',3,1,'/files/contracts/bj_001.pdf'),
  (4,5,'CONTRACT-BJ-002',1,'2020-03-01','2020-03-01','2025-02-28',3,1,'/files/contracts/bj_002.pdf'),
  (5,6,'CONTRACT-BJ-003',1,'2019-06-15','2019-06-15','2024-06-14',6,1,'/files/contracts/bj_003.pdf'),
  (6,13,'CONTRACT-BJ-006',3,'2024-11-01','2024-11-01','2025-04-30',3,1,'/files/contracts/bj_006.pdf');

-- ===================================================================
-- 薪资中心：方案、薪资项、薪资组、批次与结果
-- ===================================================================

-- 方案
INSERT INTO `salary_scheme` (
  `id`,`company_id`,`scheme_code`,`name`,`effective_date`,`status`,`description`
) VALUES
  (1,1,'SCHEME-GROUP-STD','集团标准薪资方案','2024-01-01',1,'适用于集团总部管理层'),
  (2,2,'SCHEME-BJ-TECH','北京技术人员薪资方案','2024-01-01',1,'适用于技术研发人员'),
  (3,2,'SCHEME-BJ-SALES','北京销售人员薪资方案','2024-01-01',1,'适用于销售人员，含提成'),
  (4,3,'SCHEME-SH-STD','上海标准薪资方案','2024-01-01',1,'适用于上海公司全员'),
  (5,4,'SCHEME-SZ-RD','深圳研发薪资方案','2024-01-01',1,'适用于深圳研发中心');

-- 薪资项
INSERT INTO `salary_item` (
  `id`,`scheme_id`,`item_code`,`name`,`item_type`,`calc_formula`,`is_taxable`,`is_social_base`,`is_visible`,`precision_scale`,`sort_order`
) VALUES
  -- 集团标准
  (1,1,'BASE_SALARY','基本工资',1,NULL,1,1,1,2,1),
  (2,1,'POSITION_ALLOWANCE','职务津贴',1,NULL,1,1,1,2,2),
  (3,1,'PERFORMANCE_BONUS','绩效奖金',1,NULL,1,0,1,2,3),
  (4,1,'SOCIAL_INSURANCE','社保个人部分',2,NULL,0,0,1,2,10),
  (5,1,'HOUSING_FUND','公积金个人部分',2,NULL,0,0,1,2,11),
  (6,1,'INCOME_TAX','个人所得税',3,NULL,0,0,1,2,20),
  -- 北京技术
  (7,2,'BASE_SALARY','基本工资',1,NULL,1,1,1,2,1),
  (8,2,'TECH_ALLOWANCE','技术津贴',1,NULL,1,1,1,2,2),
  (9,2,'PROJECT_BONUS','项目奖金',1,NULL,1,0,1,2,3),
  (10,2,'OVERTIME_PAY','加班费',1,NULL,1,1,1,2,4),
  (11,2,'SOCIAL_INSURANCE','社保个人部分',2,NULL,0,0,1,2,10),
  (12,2,'HOUSING_FUND','公积金个人部分',2,NULL,0,0,1,2,11),
  (13,2,'INCOME_TAX','个人所得税',3,NULL,0,0,1,2,20),
  -- 北京销售
  (14,3,'BASE_SALARY','基本工资',1,NULL,1,1,1,2,1),
  (15,3,'SALES_COMMISSION','销售提成',1,NULL,1,0,1,2,2),
  (16,3,'TRANSPORT_ALLOWANCE','交通补贴',1,NULL,1,0,1,2,3),
  (17,3,'SOCIAL_INSURANCE','社保个人部分',2,NULL,0,0,1,2,10),
  (18,3,'HOUSING_FUND','公积金个人部分',2,NULL,0,0,1,2,11),
  (19,3,'INCOME_TAX','个人所得税',3,NULL,0,0,1,2,20);

-- 薪资组
INSERT INTO `salary_group` (
  `id`,`company_id`,`group_code`,`name`,`scheme_id`,`dept_id`,`cycle`,`status`
) VALUES
  (1,1,'GROUP-MGMT','集团管理层薪资组',1,NULL,1,1),
  (2,2,'BJ-TECH-GROUP','北京技术薪资组',2,4,1,1),
  (3,2,'BJ-SALES-GROUP','北京销售薪资组',3,5,1,1),
  (4,3,'SH-ALL-GROUP','上海全员薪资组',4,NULL,1,1),
  (5,4,'SZ-RD-GROUP','深圳研发薪资组',5,13,1,1);

-- 薪资批次
INSERT INTO `salary_calc_batch` (
  `id`,`group_id`,`period`,`status`,`trigger_type`,`total_employees`,`remark`
) VALUES
  (1,1,'2024-10',2,1,3,'集团管理层10月薪资核算完成'),
  (2,2,'2024-10',2,1,4,'北京技术组10月薪资核算完成'),
  (3,3,'2024-10',2,1,1,'北京销售组10月薪资核算完成'),
  (4,1,'2024-11',2,1,3,'集团管理层11月薪资核算完成'),
  (5,2,'2024-11',2,1,5,'北京技术组11月薪资核算完成'),
  (6,3,'2024-11',2,1,1,'北京销售组11月薪资核算完成'),
  (7,1,'2024-12',1,2,3,'集团管理层12月薪资计算中'),
  (8,2,'2024-12',0,1,5,'北京技术组12月薪资待计算'),
  (9,4,'2024-12',0,1,2,'上海全员12月薪资待计算'),
  (10,5,'2024-12',0,1,2,'深圳研发12月薪资待计算');

-- 薪资结果
INSERT INTO `salary_result` (
  `id`,`batch_id`,`employee_id`,`gross_amount`,`net_amount`,`tax_amount`,`social_amount`,`details_json`,`issued`
) VALUES
  -- 2024-10
  (1,1,1,50000.00,38500.00,8500.00,3000.00,'{"BASE_SALARY":40000,"POSITION_ALLOWANCE":10000,"SOCIAL_INSURANCE":2000,"HOUSING_FUND":1000,"INCOME_TAX":8500}',1),
  (2,1,2,25000.00,20800.00,2700.00,1500.00,'{"BASE_SALARY":20000,"POSITION_ALLOWANCE":5000,"SOCIAL_INSURANCE":1000,"HOUSING_FUND":500,"INCOME_TAX":2700}',1),
  (3,1,3,30000.00,24600.00,3600.00,1800.00,'{"BASE_SALARY":25000,"POSITION_ALLOWANCE":5000,"SOCIAL_INSURANCE":1200,"HOUSING_FUND":600,"INCOME_TAX":3600}',1),
  -- 2024-11
  (4,2,4,35000.00,28200.00,4500.00,2300.00,'{"BASE_SALARY":25000,"TECH_ALLOWANCE":8000,"PROJECT_BONUS":2000,"SOCIAL_INSURANCE":1500,"HOUSING_FUND":800,"INCOME_TAX":4500}',1),
  (5,2,5,18000.00,15600.00,1200.00,1200.00,'{"BASE_SALARY":15000,"TECH_ALLOWANCE":3000,"SOCIAL_INSURANCE":800,"HOUSING_FUND":400,"INCOME_TAX":1200}',1),
  (6,4,1,52000.00,39800.00,9000.00,3200.00,'{"BASE_SALARY":40000,"POSITION_ALLOWANCE":10000,"PERFORMANCE_BONUS":2000,"SOCIAL_INSURANCE":2000,"HOUSING_FUND":1200,"INCOME_TAX":9000}',1),
  (7,5,5,19500.00,16800.00,1400.00,1300.00,'{"BASE_SALARY":15000,"TECH_ALLOWANCE":3000,"OVERTIME_PAY":1500,"SOCIAL_INSURANCE":850,"HOUSING_FUND":450,"INCOME_TAX":1400}',1),
  (8,5,13,8000.00,7200.00,200.00,600.00,'{"BASE_SALARY":6000,"TECH_ALLOWANCE":2000,"SOCIAL_INSURANCE":400,"HOUSING_FUND":200,"INCOME_TAX":200}',0);

-- ===================================================================
-- 权限中心：用户、角色、菜单、关系
-- ===================================================================

-- 用户
INSERT INTO `sys_user` (
  `id`,`tenant_id`,`username`,`password_hash`,`real_name`,`email`,`mobile`,`status`,`last_login_at`
) VALUES
  (1,1,'admin','$2a$10$N.zmdr9k7uOCQb376NoUnuTrEqWpn7VBUzjmzNjCupeOdsRIxTGIu','系统管理员','admin@huaxia.com','13800138001',1,'2024-12-01 09:00:00'),
  (2,1,'hr_director','$2a$10$N.zmdr9k7uOCQb376NoUnuTrEqWpn7VBUzjmzNjCupeOdsRIxTGIu','刘丽华','liulihua@huaxia.com','13800138002',1,'2024-12-01 08:30:00'),
  (3,1,'finance_director','$2a$10$N.zmdr9k7uOCQb376NoUnuTrEqWpn7VBUzjmzNjCupeOdsRIxTGIu','王财务','wangcaiwu@huaxia.com','13800138003',1,'2024-11-30 17:45:00');

-- 角色
INSERT INTO `sys_role` (
  `id`,`tenant_id`,`role_code`,`name`,`description`,`status`
) VALUES
  (1,1,'SUPER_ADMIN','超级管理员','拥有系统所有权限',1),
  (2,1,'GROUP_HR_DIRECTOR','集团HR总监','集团人力资源管理权限',1),
  (3,1,'GROUP_FINANCE_DIRECTOR','集团财务总监','集团财务管理权限',1);

-- 菜单/资源
INSERT INTO `sys_menu` (
  `id`,`tenant_id`,`menu_code`,`name`,`type`,`parent_id`,`path`,`method`,`status`
) VALUES
  (1,1,'DASHBOARD','工作台',1,NULL,'/dashboard',NULL,1),
  (2,1,'ORGANIZATION','组织管理',1,NULL,'/organization',NULL,1),
  (3,1,'SALARY','薪资管理',1,NULL,'/salary',NULL,1),
  (4,1,'SOCIAL','社保管理',1,NULL,'/social',NULL,1),
  (5,1,'FINANCE','财务管理',1,NULL,'/finance',NULL,1),
  (6,1,'SYSTEM','系统管理',1,NULL,'/system',NULL,1);

-- 用户角色关系
INSERT INTO `sys_user_role` (
  `id`,`tenant_id`,`user_id`,`role_id`
) VALUES
  (1,1,1,1),
  (2,1,2,2),
  (3,1,3,3);

-- 角色菜单关系（示例）
INSERT INTO `sys_role_menu` (
  `id`,`tenant_id`,`role_id`,`menu_id`
) VALUES
  (1,1,1,1),(2,1,1,2),(3,1,1,3),(4,1,1,4),(5,1,1,5),(6,1,1,6),
  (7,1,2,2),(8,1,2,3),(9,1,2,6),
  (10,1,3,5),(11,1,3,6);

-- ===================================================================
-- 社保中心：方案、参保档案、申报清单
-- ===================================================================

-- 社保方案
INSERT INTO `social_insurance_scheme` (
  `id`,`company_id`,`scheme_code`,`name`,`region_code`,`base_lower`,`base_upper`,
  `pension_rate_emp`,`pension_rate_cmp`,`medical_rate_emp`,`medical_rate_cmp`,`unemployment_rate_emp`,`unemployment_rate_cmp`,
  `injury_rate_cmp`,`maternity_rate_cmp`,`housing_rate_emp`,`housing_rate_cmp`,`effective_date`,`status`
) VALUES
  (1,1,'SIS-GROUP','集团社保方案','110000',5000.00,30000.00,8.00,16.00,2.00,10.00,0.50,0.50,0.50,0.80,7.00,7.00,'2024-01-01',1);

-- 员工参保档案
INSERT INTO `social_employee_insurance` (
  `id`,`employee_id`,`company_id`,`scheme_id`,`start_month`,`end_month`,`base_amount`,`status`
) VALUES
  (1,1,1,1,'2024-10',NULL,20000.00,1),
  (2,2,1,1,'2024-10',NULL,12000.00,1);

-- 社保申报清单
INSERT INTO `social_statement` (
  `id`,`company_id`,`period`,`total_emp_count`,`emp_contrib_amount`,`cmp_contrib_amount`,`housing_amount`,`status`,`file_ref`
) VALUES
  (1,1,'2024-10',2,400.00,800.00,560.00,3,NULL);

-- ===================================================================
-- 财务中心：科目与模板（示例）
-- ===================================================================

INSERT INTO `finance_account` (
  `id`,`company_id`,`account_code`,`name`,`parent_id`,`level_no`,`balance_direction`,`currency_code`,`status`
) VALUES
  (1,1,'5001','工资',NULL,1,1,'CNY',1),
  (2,1,'2211','应付薪酬',NULL,1,2,'CNY',1);

INSERT INTO `finance_voucher_template` (
  `id`,`company_id`,`template_code`,`name`,`scene`,`rules_json`,`status`
) VALUES
  (1,1,'VT001','薪资发放','薪资发放','{"entries":[{"accountCode":"5001","debit":true},{"accountCode":"2211","credit":true}]}',1);

-- 费用分摊方案
INSERT INTO `finance_cost_allocation` (
  `id`,`company_id`,`allocation_code`,`name`,`method`,`rules_json`,`status`
) VALUES
  (1,1,'ALLOC-SALARY-STD','薪资费用分摊方案',2,'{"rules":[{"deptId":4,"ratio":0.5},{"deptId":5,"ratio":0.3},{"deptId":13,"ratio":0.2}]}',1);

-- 示例凭证：2024-11 薪资发放
INSERT INTO `finance_voucher` (
  `id`,`company_id`,`voucher_no`,`voucher_date`,`period`,`source_scene`,`total_debit`,`total_credit`,`status`
) VALUES
  (1,1,'JV2024-11-001','2024-11-30','2024-11','薪资发放',52000.00,52000.00,2);

-- 示例分录（借：5001 工资；贷：2211 应付薪酬）
INSERT INTO `finance_voucher_entry` (
  `id`,`voucher_id`,`entry_no`,`account_id`,`debit_amount`,`credit_amount`,`summary`
) VALUES
  (1,1,1,1,52000.00,0.00,'薪资发放-集团管理层-2024-11'),
  (2,1,2,2,0.00,52000.00,'薪资发放-集团管理层-2024-11');

SET FOREIGN_KEY_CHECKS=1;