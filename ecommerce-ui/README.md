# 智能电商统计平台

基于 Vue 2 + Element UI 构建的现代化智能电商统计平台前端项目。

## 技术栈

- **框架**: Vue 2.7.14
- **UI 组件库**: Element UI
- **构建工具**: Vite 5.1.5
- **包管理工具**: pnpm
- **路由**: Vue Router 3
- **状态管理**: Vuex 3
- **HTTP 客户端**: Axios
- **样式**: SCSS

## 项目结构

```
ecommerce-ui/
├── public/                 # 静态资源
├── src/
│   ├── api/               # API 接口
│   ├── assets/            # 静态资源
│   │   └── styles/        # 全局样式
│   ├── components/        # 公共组件
│   ├── router/            # 路由配置
│   ├── store/             # Vuex 状态管理
│   ├── utils/             # 工具函数
│   ├── views/             # 页面组件
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html             # HTML 模板
├── package.json           # 项目配置
├── vite.config.js         # Vite 配置
└── README.md              # 项目说明
```

## 开发环境要求

- Node.js >= 16.0.0
- pnpm >= 7.0.0

## 安装依赖

```bash
pnpm install
```

## 开发

```bash
pnpm dev
```

## 构建

```bash
pnpm build
```

## 预览

```bash
pnpm preview
```

## 浏览器支持

- Chrome >= 87
- Firefox >= 78
- Safari >= 14
- Edge >= 88

## 开发规范

- 使用 ESLint 进行代码检查
- 使用 Prettier 进行代码格式化
- 组件命名采用 PascalCase
- 文件命名采用 kebab-case
- 样式使用 SCSS 预处理器
- 使用 Element UI 组件库进行界面开发

## 注意事项

- 项目使用 Vue 2.7.14，虽然 Vue 2 已进入维护模式，但仍然是稳定可靠的版本
- Element UI 与 Vue 2 完全兼容，提供丰富的组件库
- 使用 Vite 5.1.5 作为构建工具，提供快速的开发体验
- 所有代码都位于 `ecommerce-ui` 目录下，保持项目结构清晰
