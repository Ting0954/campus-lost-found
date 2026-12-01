-- =============================================================
-- 校园失物招领管理系统 初始数据库脚本（实验四 MVP）
-- 兼容 MySQL 5.6 / 8.x；字符集 utf8mb4
-- 执行：mysql -u root -p < init.sql
-- =============================================================
CREATE DATABASE IF NOT EXISTS lost_found_db
    DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE lost_found_db;

DROP TABLE IF EXISTS item;
CREATE TABLE item (
    id          INT NOT NULL AUTO_INCREMENT COMMENT '主键',
    title       VARCHAR(100) NOT NULL COMMENT '物品名称',
    category    VARCHAR(30)  NOT NULL DEFAULT '其他' COMMENT '分类：证件/电子/书籍/生活用品/其他',
    type        VARCHAR(10)  NOT NULL COMMENT '类型：lost=失物（我丢的），found=招领（我捡到的）',
    location    VARCHAR(100) NOT NULL COMMENT '丢失或拾获地点',
    description VARCHAR(500) DEFAULT NULL COMMENT '物品描述',
    contact     VARCHAR(50)  NOT NULL COMMENT '联系方式',
    status      VARCHAR(20)  NOT NULL DEFAULT 'open' COMMENT '状态：open=待处理，done=已完成',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='失物招领物品表';

INSERT INTO item (title, category, type, location, description, contact, status) VALUES
('黑色双肩背包', '生活用品', 'lost', '图书馆三楼自习区', '内有笔记本电脑与学生证，黑色双肩包，拉链处有小熊挂件。', '13800000001', 'open'),
('一串钥匙（带小熊挂件）', '其他', 'found', '第二食堂门口', '银色钥匙约3把，带棕色小熊挂件，拾获时间为中午。', '13800000002', 'open'),
('校园卡（母函嫣）', '证件', 'lost', '教学楼A座201', '卡面姓名母函嫣，学号24110741071，捡到请联系，必有重谢。', '13800000003', 'open');
