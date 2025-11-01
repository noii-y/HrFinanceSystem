# HR Finance System

简介
- 人事、薪资、社保、财务、报表一体化系统。
- 支持多组织、多账套与审计。

功能概览
- 组织与人事管理
- 薪资核算与发放
- 社保与公积金管理
- 财务记账与凭证
- 报表与审计
- 认证授权、文件存储、定时任务

目录
- `前端/`：前端工程（Vue3 + TS + Vite）
- `后端/`：后端聚合工程与统一应用
- `资源/`：示例数据库脚本

快速开始
```
# 启动后端统一应用（默认端口 8098）
mvn -f 后端/hr-finance-system/pom.xml -pl hr-finance-app -am spring-boot:run

# 启动前端（默认地址 http://localhost:5173/）
cd 前端
npm install
npm run dev
```

后端配置
- 路径：`后端/hr-finance-system/hr-finance-app/src/main/resources/app.yml`
- 数据源：`spring.datasource.*`
- MinIO：`minio.*`
- 上传大小：`spring.servlet.multipart.*`
- Actuator：`management.endpoints.web.exposure.include`

技术栈
- 后端：Java 8、Spring Boot、MyBatis-Plus、MySQL、Redis、RabbitMQ、MinIO、JWT、Logback
- 前端：Vue3、TypeScript、Vite、Pinia、Vue Router

参考
- 后端说明：`后端/README.md`
- 统一应用说明：`后端/hr-finance-system/hr-finance-app/README.md`