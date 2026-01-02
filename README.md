# 📚 图书管理系统

基于 Spring Boot + Vue 3 的图书管理系统，支持图书借阅、归还、管理等功能。

## ✨ 功能特性

### 👤 普通用户
- 用户注册与登录
- 浏览图书列表
- 搜索图书（书名/作者/ISBN）
- 按分类筛选图书
- 借阅图书
- 归还图书
- 查看个人借阅记录

### 👨‍💼 管理员
- 查看所有图书（包括已下架）
- 添加新图书
- 编辑图书信息
- 下架图书
- 管理图书库存

## 🛠️ 技术栈

### 后端
- Spring Boot 3.5.9
- Spring Data JPA
- MySQL 8.x
- Lombok
- Maven

### 前端
- Vue 3
- Element Plus
- Axios

## 📋 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

## 🚀 快速开始

### 1. 克隆项目
```bash
git clone https://github.com/您的用户名/library-system.git
cd library-system
```

### 2. 创建数据库
```sql
CREATE DATABASE library_db CHARACTER SET utf8mb4;
```

### 3. 修改配置
编辑 `src/main/resources/application.yml`，修改数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3308/library_db
    username: root
    password: 您的密码
```

### 4. 导入测试数据（可选）
在 MySQL 中执行 `test-data.sql` 脚本，将创建测试用户和图书数据。

### 5. 启动项目
```bash
mvn spring-boot:run
```

### 6. 访问系统
浏览器打开：http://localhost:8080/index.html

## 👥 测试账号

如果已导入测试数据，可使用以下账号登录：

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 普通用户 | reader1 | 123456 | 昵称：张三 |
| 普通用户 | reader2 | 123456 | 昵称：李四 |
| 管理员 | admin | 123456 | 拥有管理权限 |

## 📁 项目结构

```
library-system/
├── src/
│   ├── main/
│   │   ├── java/com/library/librarysystem/
│   │   │   ├── common/           # 通用类
│   │   │   ├── config/           # 配置类
│   │   │   ├── controller/       # 控制器
│   │   │   ├── entity/           # 实体类
│   │   │   ├── repository/       # 数据访问层
│   │   │   ├── service/          # 业务逻辑层
│   │   │   └── LibrarySystemApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html    # 前端页面
│   │       ├── application.yml   # 配置文件
│   │       └── application.properties
│   └── test/                     # 测试代码
├── test-data.sql                 # 测试数据
├── pom.xml                       # Maven 配置
└── README.md                     # 项目说明
```

## 📡 API 接口

### 用户接口
- `POST /api/user/register` - 用户注册
- `POST /api/user/login` - 用户登录

### 图书接口
- `GET /api/book/list` - 查询可借阅图书
- `GET /api/book/search` - 搜索图书
- `GET /api/book/category` - 按分类查询
- `GET /api/book/info/{id}` - 查询图书详情

### 借阅接口
- `POST /api/borrow/borrow` - 借阅图书
- `POST /api/borrow/return/{id}` - 归还图书
- `GET /api/borrow/my/{userId}` - 查询借阅记录

### 管理员接口
- `GET /api/book/admin/list` - 查询所有图书
- `POST /api/book/admin/add` - 添加图书
- `POST /api/book/admin/update` - 更新图书
- `DELETE /api/book/admin/delete/{id}` - 下架图书

## 💡 注意事项

1. 项目默认端口为 8080，可在 `application.yml` 中修改
2. 数据库表会自动创建（`ddl-auto: update`）
3. 注册的用户默认为普通用户，管理员需手动修改数据库 `user_type` 字段为 2
4. 密码采用明文存储，仅用于开发测试

## 📝 License

MIT License
