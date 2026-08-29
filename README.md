# 图书管理系统（Java 版）

基于 **Java Swing + TCP Socket + MySQL** 的图书管理系统。此版本是较早的桌面应用版，包含三个程序：

- **My_S1/**：独立版，直连数据库，带图形界面，可单独运行做图书增删改查
- **Server/**：TCP 服务端（端口 1234），接收客户端请求，通过 JDBC 操作数据库
- **Client/**：Swing 客户端，通过 TCP 连接 Server，提供图形操作界面

## 目录结构

```
LibrarySystemClassic/
├── My_S1/         # 独立版（直连数据库，Swing 界面）
├── Server/        # TCP 服务端
├── Client/        # Swing 客户端
└── lib/           # MySQL 驱动 jar（mysql-connector-j-9.4.0.jar）
```

## 环境要求

- JDK 11 或更高（Client 的"智能推荐"用到 `java.net.http.HttpClient`，需要 JDK 11+）
- MySQL（`library_system` 库 + `booklist` 表：`id, name, author, price`）

## 运行步骤

> ⚠️ 运行前请先把数据库连接代码里的 MySQL 密码改成你自己的。

### 1. 准备数据库

```sql
CREATE DATABASE library_system CHARACTER SET utf8mb4;
INSERT INTO booklist (name, author, price) VALUES ('Java编程思想', 'Bruce Eckel', 108.0);
```

### 2. 修改数据库密码

在两个文件里把 `your_password` 换成你的 MySQL 密码：

- `My_S1/src/dbConnect/DatabaseConnection.java`
- `Server/src/database/DBConnection.java`

### 3. 编译

用 Eclipse 直接打开相应工程（`.project` / `.classpath` 已包含），或手动编译：

```bash
# Server（需 classpath 包含 lib 下的 mysql 驱动）
javac -cp "lib/mysql-connector-j-9.4.0.jar" -d bin src/database/*.java src/control/*.java src/model/*.java src/net/*.java src/util/*.java
javac -cp "lib/mysql-connector-j-9.4.0.jar;bin" -d bin src/database/*.java src/control/*.java src/model/*.java src/net/*.java src/util/*.java

# Client
javac -d bin src/connect/*.java src/control/*.java src/ui/*.java src/util/*.java

# My_S1
javac -cp "lib/mysql-connector-j-9.4.0.jar" -d My_S1/bin My_S1/src/control/*.java My_S1/src/dbConnect/*.java My_S1/src/model/*.java My_S1/src/ui/*.java
```

### 4. 运行

| 程序 | 启动类 | 方式 |
|------|--------|------|
| My_S1 独立版 | `ui.MainClass` | 双击 `My_S1` 下入口，或直接运行 |
| Server 服务端 | `net.TCPServer` | 双击 `Server/启动服务器.bat`（需 `lib` 在 Server 同级） |
| Client 客户端 | `connect.TCPClient` | 双击 `Client/启动客户端.bat` |

先启动 **Server**，再启动 **Client**。

## 说明

- Server 与 Client 之间通过 **TCP Socket（端口 1234）** 通信，Client 再转发请求到数据库
- `books.txt` 为 My_S1 独立版初始图书数据

## License

[MIT](LICENSE)
