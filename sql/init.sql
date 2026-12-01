-- =============================================================
-- 校园失物招领管理系统 数据库脚本（实验五：登录 + 认领闭环）
-- 兼容 MySQL 5.6 / 8.x；字符集 utf8mb4
-- 执行：mysql -u root -p < init.sql
-- =============================================================
CREATE DATABASE IF NOT EXISTS lost_found_db
    DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE lost_found_db;

DROP TABLE IF EXISTS claim;
DROP TABLE IF EXISTS item;
DROP TABLE IF EXISTS `user`;

-- 用户表（演示账号：admin/123456 发布者，student/123456 普通用户）
-- password 列保存 SHA-256 盐散列，格式 saltHex:hashHex，不存储明文口令
CREATE TABLE `user` (
    username  VARCHAR(50)  NOT NULL COMMENT '登录账号',
    password  VARCHAR(100) NOT NULL COMMENT '口令盐散列（saltHex:sha256hex），不存明文',
    nickname  VARCHAR(50)  NOT NULL COMMENT '昵称',
    role      VARCHAR(10)  NOT NULL DEFAULT 'user' COMMENT '角色：user=普通用户，admin=发布者/管理员',
    PRIMARY KEY (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 物品表（publisher 为发布者账号；status：open=待处理，claimed=已认领待审核，done=已完成）
CREATE TABLE item (
    id          INT NOT NULL AUTO_INCREMENT COMMENT '主键',
    title       VARCHAR(100) NOT NULL COMMENT '物品名称',
    category    VARCHAR(30)  NOT NULL DEFAULT '其他' COMMENT '分类：证件/电子/书籍/生活用品/其他',
    type        VARCHAR(10)  NOT NULL COMMENT '类型：lost=失物（我丢的），found=招领（我捡到的）',
    location    VARCHAR(100) NOT NULL COMMENT '丢失或拾获地点',
    description VARCHAR(500) DEFAULT NULL COMMENT '物品描述',
    contact     VARCHAR(50)  NOT NULL COMMENT '联系方式',
    publisher   VARCHAR(50)  NOT NULL COMMENT '发布者账号',
    status      VARCHAR(20)  NOT NULL DEFAULT 'open' COMMENT '状态：open=待处理，claimed=已认领待审核，done=已完成',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    PRIMARY KEY (id),
    KEY idx_publisher (publisher),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='失物招领物品表';

-- 认领记录表（status：pending=待审核，approved=已通过，rejected=已拒绝）
CREATE TABLE claim (
    id          INT NOT NULL AUTO_INCREMENT COMMENT '主键',
    item_id     INT NOT NULL COMMENT '被认领物品 id',
    applicant   VARCHAR(50) NOT NULL COMMENT '认领人账号',
    message     VARCHAR(300) DEFAULT NULL COMMENT '认领留言',
    status      VARCHAR(10) NOT NULL DEFAULT 'pending' COMMENT '状态：pending/approved/rejected',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    PRIMARY KEY (id),
    KEY idx_item (item_id),
    KEY idx_applicant (applicant)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='认领记录表';

-- 演示用户（password 为口令 123456 的 SHA-256 盐散列，由 PasswordUtil 生成）
INSERT INTO `user`(username, password, nickname, role) VALUES
('admin',   '00dd95e18879378aabcc4607fff9e478:7a852aa2186492401246eff2f2ff1a24852b1714b034a071e9040ea025825bab', '管理员（发布者）', 'admin'),
('student', '5850b41940af27058237a89539c55fd0:9ee7a3c1b6c364a8052931eee50fee4d0dc9983e3399d57f1a029f8906a77879', '同学小失',         'user');

-- 初始物品（admin 发布两条，student 发布一条）
INSERT INTO item (title, category, type, location, description, contact, publisher, status) VALUES
('黑色双肩背包', '生活用品', 'lost', '图书馆三楼自习区', '内有笔记本电脑与学生证，黑色双肩包，拉链处有小熊挂件。', '13800000001', 'admin',   'open'),
('一串钥匙（带小熊挂件）', '其他', 'found', '第二食堂门口', '银色钥匙约3把，带棕色小熊挂件，拾获时间为中午。', '13800000002', 'admin',   'open'),
('校园卡（母函嫣）', '证件', 'lost', '教学楼A座201', '卡面姓名母函嫣，学号24110741071，捡到请联系，必有重谢。', '13800000003', 'student', 'open');
