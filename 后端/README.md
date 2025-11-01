# 后端目录说明（统一应用版）

简介
- 统一应用 `hr-finance-app` 作为唯一入口，提供各业务接口。
- 内置文件存储（MinIO）与定时任务（Scheduler）。

模块
- `hr-finance-parent`：Maven 父 POM
- `hr-finance-common`：公共库
- `hr-finance-auth`：认证与权限
- `hr-finance-organization`：组织与人事
- `hr-finance-salary`：薪资与计薪规则
- `hr-finance-social`：社保与公积金
- `hr-finance-finance`：财务与总账对接
- `hr-finance-report`：报表与审计
- `hr-finance-app`：统一入口（文件接口、定时任务）

运行
```
mvn -f 后端/hr-finance-system/pom.xml -pl hr-finance-app -am spring-boot:run

# 或运行已打包的 JAR
java -jar 后端/hr-finance-system/hr-finance-app/target/hr-finance-app-0.0.1-SNAPSHOT.jar
```
默认端口：`8098`

文件接口（MinIO）
- `POST /api/file/upload`（form-data：`file`，可选 `object`）
- `GET /api/file/download/{object}`
- `GET /api/file/presigned/{object}?minutes=60`

配置
- 路径：`后端/hr-finance-system/hr-finance-app/src/main/resources/app.yml`
- 数据源：`spring.datasource.*`
- MinIO：`minio.*`
- 上传大小：`spring.servlet.multipart.*`
- Actuator：`management.endpoints.web.exposure.include`
- 日志：`src/main/resources/logback-spring.xml`

定时任务
- 已启用 `@EnableScheduling`，示例任务每 5 分钟执行一次（`DemoJob`）
- 支持 `cron`、`fixedRate`、`fixedDelay`

建议
- 认证与权限：Spring Security + JWT
- 数据访问：MyBatis-Plus 或 JPA；按数据量规划分库分表
- 统一异常、日志链路与审计；外部 API 同步 Swagger/OpenAPI