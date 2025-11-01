# 财务中心（hr-finance-finance）

简介
- 会计科目与凭证模板管理，凭证生成与总账对接
- 支持费用分摊与对账

技术栈
- Spring Boot Web、MyBatis-Plus、MySQL
- Redis（缓存）、RabbitMQ（凭证生成与异步处理）

配置
- `src/main/resources/application.yml`（数据库、Redis、MQ）
- 日志：`src/main/resources/logback-spring.xml`

进度（占位）
- 科目与模板配置：TODO
- 凭证自动生成规则：TODO
- 总账接口对接：TODO
- 费用分摊策略：TODO