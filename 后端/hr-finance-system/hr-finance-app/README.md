# 统一应用（hr-finance-app）

简介
- 后端唯一启动入口，统一提供业务接口。
- 内置文件上传下载（MinIO）与定时任务（Scheduler）。

运行
```
mvn -f 后端/hr-finance-system/pom.xml -pl hr-finance-app -am spring-boot:run

# 或运行已打包的 JAR
java -jar 后端/hr-finance-system/hr-finance-app/target/hr-finance-app-0.0.1-SNAPSHOT.jar
```
默认端口：`8098`

配置
- 路径：`src/main/resources/app.yml`
- 数据源：`spring.datasource.*`
- MinIO：`minio.endpoint/accessKey/secretKey/bucket`
- 上传大小：`spring.servlet.multipart.max-file-size / max-request-size`
- Actuator：`management.endpoints.web.exposure.include`

文件接口（MinIO）
- `POST /api/file/upload`（form-data：`file`，可选 `object`）
- `GET /api/file/download/{object}`
- `GET /api/file/presigned/{object}?minutes=60`

定时任务
- 已启用 `@EnableScheduling`，示例任务每 5 分钟执行一次（`DemoJob`）
- 支持 `cron`、`fixedRate`、`fixedDelay`