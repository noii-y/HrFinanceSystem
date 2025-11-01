# 后端模块结构与关系说明

这是一份简单直观的介绍：多模块是怎么划分的、模块之间怎么协作、以及常见改动怎么做才省事。

## 顶层结构（Maven 多模块）

```
后端/hr-finance-system/
├── pom.xml
├── hr-finance-app/           # Spring Boot 应用入口与统一配置
├── hr-finance-auth/          # 认证与权限
├── hr-finance-common/        # 通用工具/异常/统一响应/基础类型
├── hr-finance-finance/       # 财务（controller/entity/mapper/service）
├── hr-finance-report/        # 报表（controller/entity/mapper/service）
├── hr-finance-salary/        # 薪资（controller/entity/mapper/service）
├── hr-finance-social/        # 社保（controller/entity/mapper/service）
└── hr-finance-organization/  # 组织（controller/entity/mapper/service）
```

## 模块职责怎么分

- `hr-finance-app`
  - 应用主类 `Application.java`，基包为 `com.noy.hr.finance`。
  - 统一 MyBatis-Plus 配置在 `config/MybatisPlusConfig.java`（分页插件等）。
  - 通过 `@MapperScan` 集中扫描各业务模块的 `mapper` 包。
  - 可扩展子包：`job`、`file`、`dashboard` 等应用层能力。

- 业务模块（finance/report/salary/social/organization）
  - `controller/` 对外暴露 REST API。
  - `service/` 封装业务逻辑。
  - `mapper/` 数据访问（MyBatis-Plus Mapper）。
  - `entity/` 领域实体与数据模型。
  - 说明：各业务模块不再重复放 `MybatisPlusConfig`，由 `app` 统一提供。

- `hr-finance-auth`
  - 登录、权限校验、令牌处理等。

- `hr-finance-common`
  - 通用工具、统一响应、异常处理、枚举与基础类型。

## 一个请求怎么走（简化版）

- 前端调用某个接口（如 `/api/finance/voucher`）。
- 命中对应模块的 `controller` 路由方法。
- 交给 `service` 处理业务逻辑。
- 通过 `mapper` 访问数据库，读写 `entity`。
- 返回统一响应（建议在 `common` 里集中定义）。

## 运行与配置要点

- 统一配置放在 `hr-finance-app/config`，由应用入口加载（避免各模块重复配置）。
- Mapper 扫描在应用层集中完成，减少每个模块的样板代码。
- 组件扫描里有排除规则：`com.noy.hr.finance..*.config..*`。如果需要加载 `common` 里的通用配置，可选择：
  - 把通用配置放到非 `config` 包；或
  - 调整 `excludeFilters`，仅排除不需要的模块级配置。

## 命名与规范

- 包前缀统一使用 `com.noy.hr.finance`。
- 模块名与业务含义一致，方便对照前端页面（finance/report/salary/social/organization）。
- 分层清晰：controller / service / mapper / entity。

## 如何新增一个领域模块（示例）

- 在父 `pom.xml` 里新增模块坐标并创建子模块目录。
- 在子模块里创建四层目录：`controller/service/mapper/entity`。
- 在 `hr-finance-app` 的 `@MapperScan` 中补充该模块的 `mapper` 包路径。
- 在 `hr-finance-common` 里复用统一响应与异常；不要重复放 MyBatis-Plus 配置。

## 结构是否合理

整体结构是合理的：应用层统一配置与扫描、业务模块分层清晰、通用能力集中在 `common`。可以优化的点：

- 如果有需要在所有模块生效的“通用配置”，建议让它不在 `config` 包下或微调 `excludeFilters`，避免被排除。
- 给各业务模块补一份简短 `README.md`（接口列表、依赖说明），可以让协作更顺畅。

## 关系速览（一句话版）

- 应用入口聚合模块 → 统一加载配置 → 路由到各模块的 controller → 走 service/mapper → 返回统一响应。