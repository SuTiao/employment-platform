# 高校智慧就业大数据分析服务平台 - 快速启动指南

## 环境准备

### 1. 开发环境要求
- **JDK**: 21
- **Maven**: 3.6 或以上版本
- **MySQL**: 8.0 或以上版本
- **Redis**: 6.0 或以上版本
- **IDE**: IntelliJ IDEA 或 Eclipse

### 2. 环境安装

#### 2.1 安装JDK
```bash
# 下载并安装JDK 21
# 配置JAVA_HOME环境变量
export JAVA_HOME=/path/to/jdk21
export PATH=$JAVA_HOME/bin:$PATH
```

#### 2.2 安装Maven
```bash
# 下载并安装Maven
# 配置MAVEN_HOME环境变量
export MAVEN_HOME=/path/to/maven
export PATH=$MAVEN_HOME/bin:$PATH
```

#### 2.3 安装MySQL
```bash
# Ubuntu/Debian
sudo apt-get install mysql-server

# CentOS/RHEL
sudo yum install mysql-server

# 启动MySQL服务
sudo systemctl start mysql
sudo systemctl enable mysql
```

#### 2.4 安装Redis
```bash
# Ubuntu/Debian
sudo apt-get install redis-server

# CentOS/RHEL
sudo yum install redis

# 启动Redis服务
sudo systemctl start redis
sudo systemctl enable redis
```

## 项目部署

### 1. 克隆项目
```bash
git clone <repository-url>
cd employment-platform
```

### 2. 数据库配置

#### 2.1 创建数据库
```sql
-- 登录MySQL
mysql -u root -p

-- 创建数据库
CREATE DATABASE employment_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建用户（可选）
CREATE USER 'employment'@'localhost' IDENTIFIED BY 'employment123';
GRANT ALL PRIVILEGES ON employment_platform.* TO 'employment'@'localhost';
FLUSH PRIVILEGES;
```

#### 2.2 执行数据库脚本
```bash
# 执行数据库初始化脚本
mysql -u root -p employment_platform < database_design.sql
```

### 3. 配置文件修改

#### 3.1 修改数据库连接配置
编辑 `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/employment_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root  # 修改为你的数据库用户名
    password: 123456  # 修改为你的数据库密码
```

#### 3.2 修改Redis配置（如果需要）
```yaml
spring:
  redis:
    host: localhost  # 修改为你的Redis主机
    port: 6379       # 修改为你的Redis端口
    password:        # 如果有密码，请填写
```

### 4. 编译和运行

#### 4.1 编译项目
```bash
# 清理并编译
mvn clean compile

# 运行测试（可选）
mvn test

# 打包
mvn clean package
```

#### 4.2 运行项目

**方式一：使用Maven运行**
```bash
mvn spring-boot:run
```

**方式二：使用JAR包运行**
```bash
# 打包
mvn clean package -DskipTests

# 运行JAR包
java -jar target/employment-platform-1.0.0.jar
```

**方式三：在IDE中运行**
1. 导入项目到IDE
2. 找到 `EmploymentPlatformApplication.java`
3. 右键运行 `main` 方法

### 5. 验证部署

#### 5.1 检查应用启动
```bash
# 查看启动日志
tail -f logs/application.log

# 或者查看控制台输出
# 看到以下信息表示启动成功：
# Started EmploymentPlatformApplication in X.XXX seconds
```

#### 5.2 测试API接口
```bash
# 测试健康检查接口
curl http://localhost:8080/actuator/health

# 测试职位列表接口
curl -X POST http://localhost:8080/api/job/page \
  -H "Content-Type: application/json" \
  -d '{"current": 1, "size": 10}'
```

## 开发指南

### 1. 项目结构说明
```
employment-platform/
├── src/main/java/com/university/employment/
│   ├── controller/     # 控制器层 - 处理HTTP请求
│   ├── service/        # 服务层 - 业务逻辑处理
│   ├── mapper/         # 数据访问层 - 数据库操作
│   ├── entity/         # 实体类 - 数据库表映射
│   ├── dto/           # 数据传输对象 - 请求参数
│   ├── vo/            # 视图对象 - 响应数据
│   ├── enums/         # 枚举类 - 常量定义
│   ├── config/        # 配置类 - 系统配置
│   ├── utils/         # 工具类 - 通用工具
│   └── common/        # 通用类 - 公共组件
├── src/main/resources/
│   ├── mapper/        # MyBatis XML映射文件
│   └── application.yml # 应用配置文件
└── pom.xml           # Maven配置文件
```

### 2. 开发规范

#### 2.1 代码规范
- 使用Lombok简化代码
- 统一使用Result包装返回结果
- 使用PageResult包装分页结果
- 异常统一处理
- 参数校验使用@Valid注解

#### 2.2 数据库规范
- 表名使用下划线命名
- 字段名使用下划线命名
- 主键统一使用id
- 创建时间和更新时间字段统一命名

#### 2.3 API规范
- RESTful风格设计
- 统一返回格式
- 请求头携带用户信息（User-Id, User-Type）

### 3. 常用开发命令

#### 3.1 Maven命令
```bash
# 清理项目
mvn clean

# 编译项目
mvn compile

# 运行测试
mvn test

# 打包项目
mvn package

# 跳过测试打包
mvn package -DskipTests

# 安装到本地仓库
mvn install

# 运行Spring Boot应用
mvn spring-boot:run
```

#### 3.2 数据库操作
```bash
# 连接数据库
mysql -u root -p employment_platform

# 查看表结构
DESCRIBE table_name;

# 查看所有表
SHOW TABLES;

# 查看表数据
SELECT * FROM table_name LIMIT 10;
```

## 常见问题

### 1. 启动问题

#### 1.1 端口被占用
```bash
# 查看端口占用
netstat -tulpn | grep :8080

# 杀死占用进程
kill -9 <PID>

# 或者修改配置文件中的端口
server:
  port: 8081
```

#### 1.2 数据库连接失败
- 检查数据库服务是否启动
- 检查数据库连接配置是否正确
- 检查数据库用户权限
- 检查防火墙设置

#### 1.3 Redis连接失败
- 检查Redis服务是否启动
- 检查Redis连接配置
- 检查Redis密码设置

### 2. 开发问题

#### 2.1 依赖下载失败
```bash
# 清理Maven缓存
mvn dependency:purge-local-repository

# 强制更新依赖
mvn clean install -U
```

#### 2.2 编译错误
- 检查JDK版本是否正确
- 检查Maven版本是否兼容
- 检查依赖版本是否冲突

### 3. 部署问题

#### 3.1 内存不足
```bash
# 增加JVM内存
java -Xms512m -Xmx1024m -jar target/employment-platform-1.0.0.jar
```

#### 3.2 日志文件过大
```bash
# 配置日志轮转
# 在application.yml中添加日志配置
logging:
  file:
    max-size: 10MB
    max-history: 30
```

## 性能优化

### 1. JVM优化
```bash
# 生产环境JVM参数
java -server -Xms2g -Xmx4g -XX:+UseG1GC -XX:MaxGCPauseMillis=200 \
     -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/tmp/heapdump.hprof \
     -jar target/employment-platform-1.0.0.jar
```

### 2. 数据库优化
- 添加适当的索引
- 优化SQL查询
- 配置连接池参数
- 定期清理历史数据

### 3. 缓存优化
- 合理使用Redis缓存
- 设置合适的过期时间
- 避免缓存穿透和雪崩

## 监控和维护

### 1. 应用监控
- 监控JVM内存使用
- 监控接口响应时间
- 监控错误率
- 监控并发量

### 2. 数据库监控
- 监控连接数
- 监控慢查询
- 监控锁等待
- 监控磁盘空间

### 3. 日志管理
- 定期清理日志文件
- 配置日志轮转
- 监控错误日志
- 设置告警机制

## 联系支持

如果在部署或开发过程中遇到问题，请：

1. 查看项目文档
2. 检查常见问题解答
3. 查看GitHub Issues
4. 联系开发团队

---

**注意**: 这是一个开发版本，生产环境部署前请进行充分测试和安全配置。

