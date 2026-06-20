# 新能源汽车销售管理系统

面向新能源汽车销售场景的 Web 管理系统，包含 **用户端商城**、**管理后台** 与 **Spring Boot 后端 API** 三部分，支持车型浏览、选配下单、合同生成、订单管理与数据统计等功能。

## 技术栈

| 模块 | 技术 |
|------|------|
| 后端 | Java 8、Spring Boot 2.5、MyBatis-Plus、MySQL、JWT |
| 用户端 | Vue 2、Webpack 3、Element UI、Vuex |
| 管理端 | Vue 2、Vue CLI、Element UI、ECharts |
| 文档 | Swagger 3（Springfox） |

## 项目结构

```
CarManagementSystem/
├── CarManagement/          # 后端 Spring Boot 服务
├── client/                 # 用户端商城（端口 8082，仅用户端）
├── vue-admin/              # 管理后台（端口 8081，正式管理端）
└── README.md
```

## 环境要求

- **JDK 1.8+**
- **Maven 3.6+**
- **Node.js 14+**（建议 16 或 18，用于前端）
- **MySQL 8.x**

## 数据库

1. 创建数据库（默认库名 `car_sql`）：

```sql
CREATE DATABASE car_sql DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入业务表结构与初始数据（如有 SQL 脚本，请导入到 `car_sql`）。

   全新环境可启用 Flyway 自动建表（`prod` profile 默认开启），或手动执行 `CarManagement/src/main/resources/db/migration/` 下的脚本。

   默认管理员账号：`admin` / `111111`（首次登录后密码自动升级为 BCrypt）

3. 修改后端数据库连接，可复制根目录 `.env.example` 为 `.env` 并设置环境变量，或直接编辑 `CarManagement/src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    password: 你的密码
```

也可通过环境变量注入（推荐生产环境）：

```bash
export DB_PASSWORD=你的密码
export JWT_SECRET=至少32字符的随机密钥
export SPRING_PROFILES_ACTIVE=dev
```

## 本地文件路径配置

上传图片与合同文件路径同样在 `application.yml` 中配置，请改为你本机绝对路径：

```yaml
file:
  upload:
    path: "/你的路径/CarManagementSystem/vue-admin/public/"
    docxpath: "/你的路径/CarManagementSystem/client/contract/"
```

- `path`：用户头像、商品图片等上传目录  
- `docxpath`：下单时生成的 Word 合同存放目录（运行时生成，不纳入 Git）

## 快速启动

### 1. 启动后端（端口 8080）

```bash
cd CarManagement
mvn spring-boot:run
```

- API 前缀：`http://localhost:8080/api`
- Swagger 文档：`http://localhost:8080/api/swagger-ui/`

### 2. 启动用户端商城（端口 8082）

```bash
cd client
npm install
npm run dev
```

访问：`http://localhost:8082`

> 开发环境下 `/api` 会代理到 `http://localhost:8080`。  
> 管理后台请使用独立的 `vue-admin`（8081），`client` 内不再包含遗留 admin 入口。

### 3. 启动管理后台（端口 8081）

```bash
cd vue-admin
npm install
npm run dev
```

访问：`http://localhost:8081`

## 端口一览

| 服务 | 端口 | 说明 |
|------|------|------|
| CarManagement | 8080 | 后端 API，`context-path: /api` |
| vue-admin | 8081 | 管理后台 |
| client | 8082 | 用户端商城 |

## 主要功能

**用户端（client）**

- 车系浏览、车型列表与详情
- 选装 / 保险 / 必要花费配置与报价
- 在线生成购车合同（Word）
- 下单、支付状态、订单查询与评论

**管理端（vue-admin）**

- 用户、车型、配件、保险、补贴管理
- 订单与订单明细管理
- 评论与数据统计看板

**后端（CarManagement）**

- RESTful API + JWT 登录鉴权
- 文件上传、合同生成（poi-tl）
- 定时任务（订单相关）

## Docker 部署（可选）

```bash
# 复制并编辑环境变量
cp .env.example .env

# 启动 MySQL + 后端
docker compose up -d
```

## CI

推送至 `main`/`master` 分支时，GitHub Actions 会自动构建后端、vue-admin 与 client。

## 构建部署

```bash
# 后端打包
cd CarManagement && mvn clean package

# 用户端构建（已修复 ES6 压缩问题）
cd client && npm run build

# 管理端构建
cd vue-admin && npm run build:prod
```

## Git 忽略说明

根目录 `.gitignore` 已配置忽略：

- `node_modules/`、`dist/`、`target/`
- IDE 配置（`.idea/`、`.vscode/`）
- 系统文件（`.DS_Store`）
- 运行时合同 `client/contract/*.docx`

克隆仓库后需在各前端目录执行 `npm install`，并在本地配置 `application.yml` 中的数据库与文件路径。

## 仓库

https://github.com/wuyu222dii/CarManagement
