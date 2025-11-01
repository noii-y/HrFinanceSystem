# 社保中心（hr-finance-social）

简介
- 社保档案、参保方案、增减员、对账单与申报表管理
- 适配各地社保局规则与接口

技术栈
- Spring Boot Web、MyBatis-Plus、MySQL
- Redis（规则缓存）、RabbitMQ（申报与对账流程）

配置
- `src/main/resources/application.yml`（数据库、Redis、MQ）
- 日志：`src/main/resources/logback-spring.xml`

进度（占位）
- 参保方案与规则模型：TODO
- 增减员流程与对账：TODO
- 申报表生成与归档：TODO
- 地方社保局对接与适配：TODO