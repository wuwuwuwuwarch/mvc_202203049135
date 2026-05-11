# 用户管理系统 (User Management System)

## 项目简介

这是一个基于 Java Servlet + JSP + MySQL 的经典 **MVC 架构** Web 应用，实现了完整的用户增删改查（CRUD）功能。项目采用 Maven 构建，打包方式为 WAR，可部署至任何支持 Servlet 4.0 的 Web 容器（如 Tomcat 9+）。

## 功能特性

- **用户登录验证**：通过用户名和密码进行身份校验
- **查询所有用户**：以列表形式展示全部用户信息
- **按 ID 查询用户**：根据用户 ID 获取单个用户详情，支持数据回显
- **新增用户**：填写表单添加新用户
- **修改用户**：编辑已有用户的信息
- **删除用户**：根据 ID 删除指定用户
- **错误处理**：查询不到用户时跳转错误提示页

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 8 | 编程语言 |
| Servlet | 4.0 | Web 控制器层 |
| JSP + JSTL | 2.3+ | 视图层模板 |
| MySQL | 8.0+ | 关系型数据库 |
| JDBC | — | 数据库连接方式 |
| Maven | 3.6+ | 构建管理工具 |
| IntelliJ IDEA | — | 集成开发环境 |

## 项目结构

```
mvc-user-management/
├── pom.xml                              # Maven 项目配置
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── pojo/
│   │   │   │   └── User.java            # 用户实体类
│   │   │   ├── dao/
│   │   │   │   └── UserDAO.java         # 数据访问层（CRUD 操作）
│   │   │   ├── util/
│   │   │   │   └── DataBaseConnection.java  # 数据库连接工具
│   │   │   └── servlet/
│   │   │       ├── QueryAllUsersServlet.java               # 查询所有用户
│   │   │       ├── QueryUserByIdServlet.java               # 按 ID 查询
│   │   │       ├── QueryUserServletByUsernameAndPassword.java  # 登录验证
│   │   │       ├── InsertUserServlet.java                  # 新增用户
│   │   │       ├── UpdateUserServlet.java                  # 修改用户
│   │   │       └── DeleteByIdServlet.java                  # 删除用户
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── web.xml             # Servlet 路由映射配置
│   │       │   └── lib/                # 项目依赖的 JAR 包
│   │       ├── index.jsp               # 用户列表主页
│   │       ├── Login.jsp               # 登录页面
│   │       ├── insertForm.jsp          # 新增用户表单
│   │       ├── editForm.jsp            # 编辑用户表单
│   │       └── error.jsp               # 错误提示页面
│   └── test/                           # 测试目录
└── target/                             # Maven 构建输出
```

## 架构设计

项目采用经典的 MVC 设计模式：

- **Model（模型层）**：`User.java` 定义数据实体；`UserDAO.java` 封装数据库访问逻辑；`DataBaseConnection.java` 管理数据库连接的创建与关闭
- **View（视图层）**：JSP 页面负责数据展示和用户交互，使用 JSTL 标签库遍历数据和构建表单
- **Controller（控制层）**：Servlet 接收 HTTP 请求，调用 DAO 层完成业务逻辑，再将结果转发到对应视图页面

## 数据库配置

项目连接本地 MySQL 数据库，需要提前创建 `jdbctest` 数据库和 `user` 表：

```sql
CREATE DATABASE jdbctest DEFAULT CHARACTER SET utf8mb4;

USE jdbctest;

CREATE TABLE user (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

数据库连接信息位于 `src/main/java/util/DataBaseConnection.java`，可根据实际环境修改 URL、用户名和密码：

```java
private final String DBURL = "jdbc:mysql://localhost:3306/jdbctest?serverTimezone=Asia/Shanghai&useSSL=false";
private final String DBUSER = "root";
private final String DBPASSWORD = "your_password";
```

## 部署运行

1. **环境准备**：确保已安装 JDK 8+、Maven 3.6+、MySQL 8.0+ 和 Tomcat 9+
2. **初始化数据库**：执行上方 SQL 建表语句
3. **配置数据库连接**：修改 `DataBaseConnection.java` 中的数据库密码
4. **构建项目**：在项目根目录执行 `mvn clean package`
5. **部署运行**：将生成的 `target/mvc-user-management-1.0-SNAPSHOT.war` 部署到 Tomcat 的 `webapps` 目录，启动 Tomcat
6. **访问应用**：浏览器打开 `http://localhost:8080/mvc-user-management-1.0-SNAPSHOT/`

## 主要页面路由

| URL 路径 | 功能 |
|----------|------|
| `/Login.jsp` | 登录页面 |
| `/QueryAllUsersServlet` | 查询并展示所有用户列表 |
| `/insertForm.jsp` | 新增用户表单 |
| `/QueryUserByIdServlet?id=N` | 查询指定用户并跳转编辑页 |
| `/InsertUserServlet` (POST) | 提交新增用户 |
| `/UpdateUserServlet` (POST) | 提交修改用户 |
| `/DeleteByIdServlet?id=N` | 删除指定用户 |

## 注意事项

- 数据库连接信息（用户名和密码）当前硬编码在代码中，生产环境建议提取到配置文件中
- 当前使用原生 JDBC 连接数据库，未使用连接池，高并发场景下性能受限
- 部分资源关闭逻辑存在优化空间，建议使用 try-with-resources 语法简化
