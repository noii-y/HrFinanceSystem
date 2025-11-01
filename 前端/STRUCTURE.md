# 前端文件结构与关系说明

这是一份轻量的结构介绍，帮助你快速看清楚目录怎么协作、页面怎么跑起来、以及常见改动要怎么做。

## 快速总览

```
前端/
├── index.html
├── vite.config.ts
├── tsconfig.json
└── src/
    ├── main.ts           # 入口：创建应用，挂载路由和状态
    ├── App.vue           # 根组件：承载布局和路由视图
    ├── layout/           # 布局组件（头部/侧边/内容容器）
    ├── router/           # 路由配置（动态导入 views）
    ├── stores/           # Pinia 状态（认证、权限等）
    ├── views/            # 业务页面（dashboard/finance/report/salary/social/org 等）
    ├── components/       # 可复用组件（含 dashboard 子组件）
    ├── api/              # 接口模块（统一基于 http.ts）
    ├── types/            # 公共类型（crud、dashboard 等）
    ├── mock/             # 演示/回退数据（如 dashboard）
    ├── composables/      # 组合式函数（如 useCrud）
    ├── directives/       # 自定义指令
    ├── utils/            # 工具函数
    └── assets/           # 静态资源
```

## 页面是怎么工作的

- 路由到视图：`router/index.ts` 里定义路径，按需加载 `views/*` 页面。
- 视图到组件：`views/*` 页面组合 `components/*` 里的通用组件来展示内容。
- 获取数据：页面通过 `api/*` 调用接口；`api/*` 统一用 `api/http.ts` 的 axios 客户端（带鉴权与错误处理）。
- 类型与回退：`types/*` 定义数据结构；当接口失败时，用 `mock/*` 提供的回退数据保证页面不空白。
- 登录与权限：路由守卫依赖 `stores/auth` 和 `stores/permission`，控制跳转和权限访问。
- 布局承载：`layout/*` 提供通用外壳，子路由在其中渲染具体页面。

## 常用路径别名（统一导入）

- `@` 指向 `src`
- `@types` 指向 `src/types`
- `@mock` 指向 `src/mock`

示例：

```
import { SearchResult } from '@/types/crud'
import { kpiData } from '@mock/dashboard'
```

## 你经常会做的事

- 新增一个页面：在 `views/` 建 `xxx/Index.vue`，然后在 `router/index.ts` 里加一条路由（使用动态导入）。
- 调用一个接口：在 `api/` 写模块函数，用 `http.ts` 发请求；在页面中引入；类型从 `types/` 导入。
- 复用一个组件：直接从 `components/` 引入；如果是仪表盘相关，通常在 `components/dashboard/` 里能找到。

## 命名约定

- 目录与文件名用小写清晰表达含义（如 `views/finance`、`views/salary`）。
- 组件文件用 PascalCase（如 `WelcomeSection.vue`）。
- 业务目录与后端领域一致，减少“前后端对不上”的情况（finance/report/salary/social 等）。

## 结构是否合理

整体结构是合理的：职责清晰、依赖关系直观、开发路径简洁。为了更统一，建议把 `views/org` 重命名为 `views/organization`（需要同步路由与引用）。此外，`mock` 可以加一个简单开关（用 `import.meta.env`），在生产环境自动关闭回退数据。

## 关系速览（一句话版）

- 路由驱动视图 → 视图组合组件 → 组件/视图用 API 拉数据 → API 用 http 客户端 → 类型在 `types`，失败兜底在 `mock`。