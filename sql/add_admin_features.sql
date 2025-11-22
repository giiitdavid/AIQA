-- 新增管理員功能的資料庫遷移腳本 04
-- 執行時間：2025-11-21

USE `aiqa`;

-- 為使用者表格新增使用者角色字段
ALTER TABLE `user` ADD COLUMN `userRole` VARCHAR(20) DEFAULT 'user' COMMENT '使用者角色（user/admin）' AFTER `avatar`;

-- 在關卡表中新增優先權字段
ALTER TABLE `level` ADD COLUMN `priority` INT DEFAULT 0 COMMENT '關卡優先權（0-普通，99-推薦，999-精選，9999-置頂）' AFTER `targetSalary`;

-- 新增索引
ALTER TABLE `user` ADD INDEX `idx_userRole` (`userRole`);
ALTER TABLE `level` ADD INDEX `idx_priority` (`priority`);

-- 建立一個管理員使用者（可選，用於測試）
-- 注意：密碼是 'admin123' 經過MD5加鹽加密後的結果
INSERT INTO `user` (`username`, `password`, `nickname`, `userRole`, `salary`)
VALUES ('admin', 'c8837b23ff8aaa8a2dde915473ce0991', '系統管理員', 'admin', 50000)
ON DUPLICATE KEY UPDATE `userRole` = 'admin';

-- 驗證欄位是否新增成功
DESC `user`;
DESC `level`;

-- 查看管理員用戶
SELECT id, username, nickname, userRole FROM `user` WHERE userRole = 'admin';