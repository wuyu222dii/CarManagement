# New Energy Vehicle Sales Management System

A web management system for new energy vehicle sales, consisting of a **customer storefront**, an **admin dashboard**, and a **Spring Boot backend API**. It supports vehicle browsing, configuration and ordering, contract generation, order management, and data analytics.

## Tech Stack

| Module | Technologies |
|--------|--------------|
| Backend | Java 8, Spring Boot 2.5, MyBatis-Plus, MySQL, JWT |
| Customer | Vue 2, Webpack 3, Element UI, Vuex |
| Admin | Vue 2, Vue CLI, Element UI, ECharts |
| Docs | Swagger 3 (Springfox) |

## Project Structure

```
CarManagementSystem/
├── CarManagement/          # Spring Boot backend
├── client/                 # Customer storefront (port 8082)
├── vue-admin/              # Admin dashboard (port 8081)
└── README.md
```

## Prerequisites

- **JDK 1.8+**
- **Maven 3.6+**
- **Node.js 14+** (16 or 18 recommended for frontend)
- **MySQL 8.x**

## Database

1. Create the database (default name `car_sql`):

```sql
CREATE DATABASE car_sql DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Import the schema and seed data (if SQL scripts are available, import them into `car_sql`).

   For a fresh environment, enable Flyway auto-migration (`prod` profile enables it by default), or run the scripts under `CarManagement/src/main/resources/db/migration/` manually.

   Default admin account: `admin` / `111111` (password is automatically upgraded to BCrypt on first login)

3. Configure the backend database connection. Copy `.env.example` to `.env` at the project root and set environment variables, or edit `CarManagement/src/main/resources/application-dev.yml` directly:

```yaml
spring:
  datasource:
    password: your_password
```

You can also inject credentials via environment variables (recommended for production):

```bash
export DB_PASSWORD=your_password
export JWT_SECRET=a_random_secret_of_at_least_32_characters
export SPRING_PROFILES_ACTIVE=dev
```

## Local File Path Configuration

Upload paths for images and contract files are also configured in `application.yml`. Update them to absolute paths on your machine:

```yaml
file:
  upload:
    path: "/your/path/CarManagementSystem/vue-admin/public/"
    docxpath: "/your/path/CarManagementSystem/client/contract/"
```

- `path`: Upload directory for avatars, product images, etc.
- `docxpath`: Directory for Word contracts generated at checkout (runtime-generated, not tracked by Git)

## Quick Start

### 1. Start the backend (port 8080)

```bash
cd CarManagement
mvn spring-boot:run
```

- API base: `http://localhost:8080/api`
- Swagger UI: `http://localhost:8080/api/swagger-ui/`

### 2. Start the customer storefront (port 8082)

```bash
cd client
npm install
npm run dev
```

Open: `http://localhost:8082`

> In development, `/api` is proxied to `http://localhost:8080`.  
> Use the standalone `vue-admin` app (port 8081) for the admin dashboard; the legacy admin entry inside `client` has been removed.

### 3. Start the admin dashboard (port 8081)

```bash
cd vue-admin
npm install
npm run dev
```

Open: `http://localhost:8081`

## Ports

| Service | Port | Description |
|---------|------|-------------|
| CarManagement | 8080 | Backend API, `context-path: /api` |
| vue-admin | 8081 | Admin dashboard |
| client | 8082 | Customer storefront |

## Main Features

**Customer (client)**

- Series browsing, model list and details
- Options / insurance / mandatory fees configuration and quoting
- Online purchase contract generation (Word)
- Ordering, payment status, order lookup, and reviews

**Admin (vue-admin)**

- User, model, parts, insurance, and subsidy management
- Order and order-detail management
- Reviews and analytics dashboard

**Backend (CarManagement)**

- RESTful API + JWT authentication
- File upload and contract generation (poi-tl)
- Scheduled tasks (order-related)

## Docker Deployment (Optional)

```bash
# Copy and edit environment variables
cp .env.example .env

# Start MySQL + backend
docker compose up -d
```

## CI

On push to `main`/`master`, GitHub Actions builds the backend, vue-admin, and client automatically.

## Build & Deploy

```bash
# Backend package
cd CarManagement && mvn clean package

# Customer build (ES6 minification issue fixed)
cd client && npm run build

# Admin build
cd vue-admin && npm run build:prod
```

## Git Ignore Notes

The root `.gitignore` already ignores:

- `node_modules/`, `dist/`, `target/`
- IDE configs (`.idea/`, `.vscode/`)
- System files (`.DS_Store`)
- Runtime contracts `client/contract/*.docx`

After cloning, run `npm install` in each frontend directory and configure the database and file paths in `application.yml` locally.

## Repository

https://github.com/wuyu222dii/CarManagement
