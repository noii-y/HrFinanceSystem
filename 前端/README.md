# 前端说明

简介
- 技术栈：Vue3、TypeScript、Vite、Pinia、Vue Router

运行
```
npm install
npm run dev
```
默认地址：`http://localhost:5173/`

目录结构
- `src/api/`：接口模块（org、salary、social、finance）
- `src/views/`：业务页面
- `src/components/`：通用组件（表格、表单、上传、权限按钮）
- `src/stores/`：Pinia 状态管理
- `src/router/`：动态路由（结合权限与菜单）
- `src/utils/`：工具方法（请求封装、权限、字典、格式化）
- `src/types/`：类型定义
- `src/assets/`：静态资源

约定
- 接口按领域组织，统一请求与错误处理
- 路由基于权限动态生成，保留登录与白名单
- 组件与样式统一规范，预留国际化与主题