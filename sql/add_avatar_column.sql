-- 給用戶表添加頭像字段的遷移腳本 01

USE `aiqa`;

-- 添加頭像字段
ALTER TABLE `user` ADD COLUMN `avatar` VARCHAR(512) DEFAULT NULL COMMENT '用戶頭像URL' AFTER `nickname`;

-- 驗證字段是否添加成功
DESC `user`;