# 权限中心（hr-finance-auth）

简介
- 用户、角色、权限、数据权限与操作日志管理
- 支持多租户与细粒度访问控制

技术栈
- Spring Security、Spring Boot Web、JWT（jjwt）
- Redis（会话与黑名单）、可选审计日志存储

配置
- `src/main/resources/application.yml`（Redis、JWT、数据源）
- 日志：`src/main/resources/logback-spring.xml`

进度（占位）
- 多租户隔离策略：TODO
- 细粒度权限与数据范围：TODO
- 令牌签发与续期：TODO
- 操作日志与审计：TODO