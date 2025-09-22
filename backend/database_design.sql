-- 高校智慧就业大数据分析服务平台数据库设计

-- 用户表
CREATE TABLE `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `real_name` varchar(50) NOT NULL COMMENT '真实姓名',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
  `user_type` tinyint(1) NOT NULL DEFAULT '1' COMMENT '用户类型：1-学生，2-HR，3-教师，4-管理员',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 学生信息表
CREATE TABLE `student_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `student_no` varchar(20) NOT NULL COMMENT '学号',
  `college` varchar(100) NOT NULL COMMENT '学院',
  `major` varchar(100) NOT NULL COMMENT '专业',
  `grade` varchar(10) NOT NULL COMMENT '年级',
  `class_name` varchar(50) DEFAULT NULL COMMENT '班级',
  `gender` tinyint(1) DEFAULT NULL COMMENT '性别：0-女，1-男',
  `birth_date` date DEFAULT NULL COMMENT '出生日期',
  `political_status` varchar(50) DEFAULT NULL COMMENT '政治面貌',
  `native_place` varchar(100) DEFAULT NULL COMMENT '籍贯',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  UNIQUE KEY `uk_student_no` (`student_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';

-- 企业信息表
CREATE TABLE `company_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '企业ID',
  `company_name` varchar(200) NOT NULL COMMENT '企业名称',
  `company_code` varchar(50) DEFAULT NULL COMMENT '企业代码',
  `industry` varchar(100) DEFAULT NULL COMMENT '行业',
  `company_size` varchar(50) DEFAULT NULL COMMENT '企业规模',
  `company_type` varchar(50) DEFAULT NULL COMMENT '企业类型',
  `address` varchar(255) DEFAULT NULL COMMENT '地址',
  `website` varchar(255) DEFAULT NULL COMMENT '官网',
  `description` text COMMENT '企业描述',
  `logo` varchar(255) DEFAULT NULL COMMENT '企业logo',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `is_verified` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否认证：0-未认证，1-已认证',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_company_name` (`company_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业信息表';

-- HR信息表
CREATE TABLE `hr_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `company_id` bigint(20) NOT NULL COMMENT '企业ID',
  `department` varchar(100) DEFAULT NULL COMMENT '部门',
  `position` varchar(100) DEFAULT NULL COMMENT '职位',
  `work_phone` varchar(20) DEFAULT NULL COMMENT '工作电话',
  `work_email` varchar(100) DEFAULT NULL COMMENT '工作邮箱',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  KEY `idx_company_id` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='HR信息表';

-- 职位表
CREATE TABLE `job_position` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '职位ID',
  `company_id` bigint(20) NOT NULL COMMENT '企业ID',
  `hr_id` bigint(20) NOT NULL COMMENT 'HR ID',
  `title` varchar(200) NOT NULL COMMENT '职位标题',
  `industry` varchar(100) DEFAULT NULL COMMENT '行业',
  `city` varchar(50) DEFAULT NULL COMMENT '城市',
  `salary_min` int(11) DEFAULT NULL COMMENT '最低薪资',
  `salary_max` int(11) DEFAULT NULL COMMENT '最高薪资',
  `education_requirement` varchar(50) DEFAULT NULL COMMENT '学历要求',
  `work_experience` varchar(50) DEFAULT NULL COMMENT '工作经验要求',
  `job_type` varchar(50) DEFAULT NULL COMMENT '工作类型',
  `description` text COMMENT '职位描述',
  `requirements` text COMMENT '任职要求',
  `benefits` text COMMENT '福利待遇',
  `deadline` datetime DEFAULT NULL COMMENT '截止日期',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-下架，1-上架',
  `view_count` int(11) NOT NULL DEFAULT '0' COMMENT '浏览次数',
  `apply_count` int(11) NOT NULL DEFAULT '0' COMMENT '投递次数',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_hr_id` (`hr_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='职位表';

-- 简历表
CREATE TABLE `resume` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '简历ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `title` varchar(200) NOT NULL COMMENT '简历标题',
  `basic_info` json COMMENT '基本信息',
  `education_info` json COMMENT '教育经历',
  `project_info` json COMMENT '项目经历',
  `skill_info` json COMMENT '技能信息',
  `award_info` json COMMENT '获奖信息',
  `attachment_url` varchar(255) DEFAULT NULL COMMENT '附件URL',
  `completeness` int(3) NOT NULL DEFAULT '0' COMMENT '完整度百分比',
  `is_default` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否默认简历',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student_id` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='简历表';

-- 投递记录表
CREATE TABLE `job_application` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '投递ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `job_id` bigint(20) NOT NULL COMMENT '职位ID',
  `resume_id` bigint(20) NOT NULL COMMENT '简历ID',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：1-已投递，2-已查看，3-已邀约，4-已录用，5-已淘汰',
  `message` text COMMENT '消息内容',
  `attachment_url` varchar(255) DEFAULT NULL COMMENT '附件URL',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_job` (`student_id`, `job_id`),
  KEY `idx_job_id` (`job_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='投递记录表';

-- 投递状态变更记录表
CREATE TABLE `application_status_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `application_id` bigint(20) NOT NULL COMMENT '投递ID',
  `from_status` tinyint(1) DEFAULT NULL COMMENT '原状态',
  `to_status` tinyint(1) NOT NULL COMMENT '新状态',
  `operator_id` bigint(20) NOT NULL COMMENT '操作人ID',
  `operator_type` tinyint(1) NOT NULL COMMENT '操作人类型：1-学生，2-HR，3-教师，4-管理员',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_application_id` (`application_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='投递状态变更记录表';

-- 职位收藏表
CREATE TABLE `job_favorite` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `job_id` bigint(20) NOT NULL COMMENT '职位ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_job` (`student_id`, `job_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='职位收藏表';

-- 活动表
CREATE TABLE `activity` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `title` varchar(200) NOT NULL COMMENT '活动标题',
  `type` tinyint(1) NOT NULL COMMENT '活动类型：1-宣讲会，2-双选会',
  `description` text COMMENT '活动描述',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `location` varchar(255) NOT NULL COMMENT '地点',
  `max_participants` int(11) DEFAULT NULL COMMENT '最大参与人数',
  `current_participants` int(11) NOT NULL DEFAULT '0' COMMENT '当前参与人数',
  `organizer_id` bigint(20) NOT NULL COMMENT '组织者ID（教师ID）',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：0-取消，1-正常，2-已结束',
  `registration_deadline` datetime DEFAULT NULL COMMENT '报名截止时间',
  `check_in_qr_code` varchar(255) DEFAULT NULL COMMENT '签到二维码',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_organizer_id` (`organizer_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- 活动报名表
CREATE TABLE `activity_registration` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `activity_id` bigint(20) NOT NULL COMMENT '活动ID',
  `student_id` bigint(20) DEFAULT NULL COMMENT '学生ID',
  `company_id` bigint(20) DEFAULT NULL COMMENT '企业ID',
  `participant_type` tinyint(1) NOT NULL COMMENT '参与者类型：1-学生，2-企业',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：1-待审核，2-已通过，3-已驳回',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_activity_student` (`activity_id`, `student_id`),
  UNIQUE KEY `uk_activity_company` (`activity_id`, `company_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动报名表';

-- 通知表
CREATE TABLE `notification` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '通知ID',
  `receiver_id` bigint(20) NOT NULL COMMENT '接收者ID',
  `receiver_type` tinyint(1) NOT NULL COMMENT '接收者类型：1-学生，2-HR，3-教师，4-管理员',
  `title` varchar(200) NOT NULL COMMENT '通知标题',
  `content` text NOT NULL COMMENT '通知内容',
  `type` tinyint(1) NOT NULL COMMENT '通知类型：1-系统消息，2-投递状态，3-活动提醒',
  `related_id` bigint(20) DEFAULT NULL COMMENT '关联ID',
  `is_read` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否已读：0-未读，1-已读',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `read_time` datetime DEFAULT NULL COMMENT '阅读时间',
  PRIMARY KEY (`id`),
  KEY `idx_receiver` (`receiver_id`, `receiver_type`),
  KEY `idx_is_read` (`is_read`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知表';

-- 企业资质审核表
CREATE TABLE `company_audit` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `company_id` bigint(20) NOT NULL COMMENT '企业ID',
  `auditor_id` bigint(20) NOT NULL COMMENT '审核人ID（教师ID）',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态：1-待审核，2-已通过，3-已驳回',
  `audit_materials` json COMMENT '审核材料',
  `audit_opinion` text COMMENT '审核意见',
  `audit_time` datetime DEFAULT NULL COMMENT '审核时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_company_id` (`company_id`),
  KEY `idx_auditor_id` (`auditor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业资质审核表';

-- 操作日志表
CREATE TABLE `operation_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `user_type` tinyint(1) NOT NULL COMMENT '用户类型',
  `operation` varchar(100) NOT NULL COMMENT '操作',
  `method` varchar(200) DEFAULT NULL COMMENT '请求方法',
  `params` text COMMENT '请求参数',
  `ip` varchar(50) DEFAULT NULL COMMENT 'IP地址',
  `location` varchar(100) DEFAULT NULL COMMENT '操作地点',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

