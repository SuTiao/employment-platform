# 高校智慧就业大数据分析服务平台

## 项目简介

这是一个基于Spring Boot的高校智慧就业大数据分析服务平台后端系统，为高校学生、HR、教师和管理员提供完整的就业服务功能。

## 技术栈

- **后端框架**: Spring Boot 2.7.14
- **数据库**: MySQL 8.0
- **ORM框架**: MyBatis Plus 3.5.3.1
- **连接池**: Druid 1.2.18
- **安全框架**: Spring Security
- **JWT**: JJWT 0.11.5
- **工具类**: Hutool 5.8.20
- **JSON处理**: FastJSON 2.0.32
- **缓存**: Redis

## 项目结构

```
src/main/java/com/university/employment/
├── controller/          # 控制器层
│   ├── JobPositionController.java      # 职位管理
│   ├── JobApplicationController.java   # 投递记录管理
│   ├── ResumeController.java           # 简历管理
│   ├── ActivityController.java         # 活动管理
│   └── NotificationController.java     # 通知管理
├── service/            # 服务层
│   ├── JobPositionService.java
│   ├── JobApplicationService.java
│   ├── ResumeService.java
│   ├── ActivityService.java
│   ├── NotificationService.java
│   └── impl/           # 服务实现类
├── mapper/             # 数据访问层
│   ├── JobPositionMapper.java
│   ├── JobApplicationMapper.java
│   ├── ResumeMapper.java
│   ├── ActivityMapper.java
│   ├── NotificationMapper.java
│   └── ...
├── entity/             # 实体类
│   ├── BaseEntity.java
│   ├── SysUser.java
│   ├── StudentInfo.java
│   ├── CompanyInfo.java
│   ├── JobPosition.java
│   ├── Resume.java
│   ├── JobApplication.java
│   └── ...
├── dto/                # 数据传输对象
│   ├── JobSearchDTO.java
│   ├── JobApplicationDTO.java
│   └── ...
├── vo/                 # 视图对象
│   ├── JobPositionVO.java
│   ├── JobApplicationVO.java
│   └── ...
├── enums/              # 枚举类
│   ├── UserType.java
│   ├── ApplicationStatus.java
│   ├── ActivityType.java
│   └── NotificationType.java
├── config/             # 配置类
│   ├── MybatisPlusConfig.java
│   └── SecurityConfig.java
├── utils/              # 工具类
│   └── JwtUtils.java
├── common/             # 通用类
│   ├── Result.java
│   └── PageResult.java
└── EmploymentPlatformApplication.java  # 启动类
```

## 核心功能模块

### 1. 学生端功能
- **职位浏览**: 支持多条件筛选（行业/城市/薪资/学历/关键字）
- **职位详情**: 展示职位描述、要求、截止日期
- **一键投递**: 支持简历投递和收藏
- **我的投递**: 表格+时间线展示投递状态变更
- **简历中心**: 分步表单、附件上传、PDF预览导出
- **活动列表**: 宣讲会/双选会日程、报名状态
- **通知中心**: 系统消息、投递状态、活动提醒

### 2. HR端功能
- **职位发布/管理**: 卡片/表格视图，支持上下架、复制、批量操作
- **候选人处理**: 左侧候选人列表+右侧简历预览，状态流转
- **校招活动**: 活动日历、规则说明、报名表管理
- **数据统计**: 曝光/浏览/投递量统计

### 3. 教师端功能
- **活动管理**: 创建活动、企业报名审核、导出报名名单
- **学生就业看板**: 行业分布、岗位类别分布、地区流向统计
- **企业入校考核**: 企业资质材料审核、历史记录管理

### 4. 管理员端功能
- **用户管理**: 用户和角色管理
- **操作日志**: 系统操作记录
- **权限管理**: 教师和HR端管理界面

## 数据库设计

### 核心表结构
- `sys_user`: 用户表
- `student_info`: 学生信息表
- `company_info`: 企业信息表
- `hr_info`: HR信息表
- `job_position`: 职位表
- `resume`: 简历表
- `job_application`: 投递记录表
- `application_status_log`: 投递状态变更记录表
- `job_favorite`: 职位收藏表
- `activity`: 活动表
- `activity_registration`: 活动报名表
- `notification`: 通知表
- `company_audit`: 企业资质审核表
- `operation_log`: 操作日志表

## API接口设计

### 职位相关接口
- `POST /api/job/page` - 分页查询职位列表
- `GET /api/job/{jobId}` - 获取职位详情
- `POST /api/job/publish` - 发布职位（HR端）
- `PUT /api/job/{jobId}` - 更新职位（HR端）
- `PUT /api/job/{jobId}/status` - 上下架职位（HR端）

### 投递相关接口
- `POST /api/application/apply` - 投递职位（学生端）
- `GET /api/application/student/page` - 查询学生投递记录
- `GET /api/application/hr/page` - 查询HR端投递记录
- `PUT /api/application/{applicationId}/status` - 更新投递状态（HR端）

### 简历相关接口
- `POST /api/resume` - 创建简历
- `PUT /api/resume/{resumeId}` - 更新简历
- `GET /api/resume/student` - 获取学生简历列表
- `PUT /api/resume/{resumeId}/default` - 设置默认简历

### 活动相关接口
- `GET /api/activity/page` - 分页查询活动列表
- `POST /api/activity` - 创建活动（教师端）
- `POST /api/activity/{activityId}/register` - 报名活动
- `PUT /api/activity/registration/{registrationId}/audit` - 审核活动报名（教师端）

### 通知相关接口
- `GET /api/notification/page` - 分页查询用户通知
- `PUT /api/notification/{notificationId}/read` - 标记通知为已读
- `GET /api/notification/unread-count` - 获取未读通知数量

## 部署说明

### 环境要求
- JDK 8+
- MySQL 8.0+
- Redis 6.0+
- Maven 3.6+

### 启动步骤
1. 创建数据库并执行 `database_design.sql` 脚本
2. 修改 `application.yml` 中的数据库连接配置
3. 运行 `mvn clean install` 编译项目
4. 运行 `java -jar target/employment-platform-1.0.0.jar` 启动应用

### 配置说明
- 数据库连接配置在 `application.yml` 中
- JWT密钥在 `JwtUtils.java` 中配置
- 文件上传路径和大小限制在配置文件中设置

## 开发规范

### 代码规范
- 使用Lombok简化代码
- 统一使用Result包装返回结果
- 使用PageResult包装分页结果
- 异常统一处理
- 参数校验使用@Valid注解

### 数据库规范
- 表名使用下划线命名
- 字段名使用下划线命名
- 主键统一使用id
- 创建时间和更新时间字段统一命名
- 逻辑删除字段统一使用deleted

### API规范
- RESTful风格设计
- 统一返回格式
- 统一异常处理
- 请求头携带用户信息（User-Id, User-Type）

## 扩展功能

### 待实现功能
- 文件上传和下载
- PDF简历导出
- 二维码生成
- 数据统计和报表
- 消息推送
- 缓存优化
- 日志记录

### 性能优化
- Redis缓存
- 数据库索引优化
- 分页查询优化
- 异步处理

## 联系方式

如有问题，请联系开发团队。

