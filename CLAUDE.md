# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 技术栈

- Java 11, Spring Boot 2.7.18, MyBatis 3, Lombok
- H2 (dev, 内存库) / MySQL (prod)
- Maven 构建

## 常用命令

```bash
# 编译（跳过测试）
mvn clean package -DskipTests

# 运行测试
mvn test

# 运行单个测试类
mvn test -Dtest=AiFrameworkApplicationTests

# 启动（dev 环境, H2 内存库, 默认）
mvn spring-boot:run

# 启动（prod 环境, MySQL）
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

服务地址：`http://localhost:8080/api`
H2 控制台：`http://localhost:8080/api/h2-console`（JDBC URL: `jdbc:h2:mem:framework`）

## 架构分层（四层 DDD）

```
com.ai.framework
├── adapter/web/              # 适配层 - REST 控制器，薄层只做参数转换
├── application/              # 应用层 - 用例编排，事务边界
│   ├── command/              # 命令对象（如 UserCreateCommand）
│   ├── query/                # 查询对象
│   └── service/impl/         # 应用服务实现
├── domain/                   # 领域层 - 业务规则（纯 Java，无框架注解）
│   ├── model/                # 领域实体（如 User，含行为方法）
│   ├── repository/           # 仓储接口
│   └── service/              # 领域服务
├── infrastructure/           # 基础设施层 - 持久化实现
│   ├── config/               # 领域服务 Bean 配置
│   ├── converter/            # DO ↔ Domain 转换器
│   └── persistence/
│       ├── dataobject/       # 数据库对象 DO（如 UserDO）
│       ├── mapper/           # MyBatis Mapper 接口
│       └── repository/       # 仓储实现
├── util/                     # 工具类（StringUtil, DateUtil, NumberUtil）
└── common/                   # 通用层（Result, BusinessException, GlobalExceptionHandler）
```

依赖方向：`adapter → application → domain ← infrastructure`

## 关键约定

- **统一响应**：所有 Controller 返回值包装为 `Result<T>`，成功用 `Result.ok()`，失败 throw `BusinessException`。
- **异常处理**：`GlobalExceptionHandler` 捕获 `BusinessException`（400）、`MethodArgumentNotValidException`（400）、`Exception`（500）。
- **事务**：应用服务层（`application/service/impl/`）加 `@Transactional(rollbackFor = Exception.class)`。
- **领域层纯净**：`domain/` 下无 Spring/MyBatis 注解，通过工厂方法（`User.create()`）和行为方法（`isValid()`, `markDeleted()`）表达业务规则。
- **仓储模式**：`domain/repository/UserRepository` 接口返回 `Optional<User>`，`save()` 返回持久化后的实体。
- **数据库**：表名 `sys_` 前缀，下划线命名，MyBatis 配置 `map-underscore-to-camel-case: true`。
- **MyBatis XML**：`src/main/resources/mapper/`，namespace 指向 `infrastructure.persistence.mapper` 包。

## 扩展新模块的步骤

1. `domain/model/` 添加领域实体（纯 Java，含行为方法）
2. `domain/repository/` 添加仓储接口
3. `infrastructure/persistence/dataobject/` 添加 DO
4. `infrastructure/persistence/mapper/` 添加 Mapper 接口 + XML
5. `infrastructure/persistence/repository/` 添加仓储实现
6. `infrastructure/converter/` 添加转换器
7. `application/command/` 或 `query/` 添加命令/查询对象
8. `application/service/` 添加应用服务接口 + 实现
9. `adapter/web/` 添加控制器