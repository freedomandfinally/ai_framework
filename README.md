# AI Framework

基于 Spring Boot 3 + MyBatis 的 Java Web 项目骨架。

## 技术栈

- Java 11+
- Spring Boot 2.7
- MyBatis 3
- H2（开发）/ MySQL（生产）
- Lombok

## 项目结构

```
src/main/java/com/ai/framework/
├── AiFrameworkApplication.java   # 启动类
├── common/                       # 统一响应、异常处理
├── config/                       # 配置类（按需扩展）
├── controller/                   # REST 接口
├── dto/                          # 请求/响应对象
├── entity/                       # 数据库实体
├── mapper/                       # MyBatis Mapper 接口
└── service/                      # 业务层
src/main/resources/
├── application.yml
├── application-dev.yml           # H2 内存库
├── application-prod.yml          # MySQL
├── schema.sql
└── mapper/                       # MyBatis XML
```

## 快速开始

```bash
# 编译
mvn clean package -DskipTests

# 运行（默认 dev 配置，H2 内存库）
mvn spring-boot:run
```

服务地址：`http://localhost:8080/api`

H2 控制台：`http://localhost:8080/api/h2-console`（JDBC URL: `jdbc:h2:mem:framework`）

## API 示例

| 方法   | 路径              | 说明     |
|--------|-------------------|----------|
| GET    | /api/users        | 用户列表 |
| GET    | /api/users/{id}   | 用户详情 |
| POST   | /api/users        | 创建用户 |
| DELETE | /api/users/{id}   | 删除用户 |

创建用户请求体：

```json
{
  "username": "alice",
  "email": "alice@example.com"
}
```

## 生产环境

使用 MySQL 时指定 profile：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

并设置环境变量 `DB_PASSWORD`，或修改 `application-prod.yml`。

## 扩展新模块

1. 在 `entity` 添加实体
2. 在 `mapper` 添加接口 + `resources/mapper` 添加 XML
3. 在 `service` 实现业务逻辑
4. 在 `controller` 暴露 REST 接口
