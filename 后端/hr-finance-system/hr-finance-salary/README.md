# 薪酬中心（hr-finance-salary）

简介
- 薪资方案与薪资组管理，薪资核算与发放
- 个税计算与社保公积金联动；支持多税区

技术栈
- Spring Boot Web、MyBatis-Plus、MySQL
- Redis（缓存）、RabbitMQ（任务与事件）
- 规划对接智能核算引擎（规则/公式/脚本）

配置
- `src/main/resources/application.yml`（数据库、Redis、MQ）
- 日志：`src/main/resources/logback-spring.xml`

进度（占位）
- 计薪规则引擎对接：TODO
- 个税与社保计算：TODO
- 批量核算与发放：TODO
- 多税区与多社保局配置：TODO