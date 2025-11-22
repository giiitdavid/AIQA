-- 給關卡表添加學習方向字段的遷移腳本 02
-- 執行時間：2025-11-21

USE `aiqa`;

-- 添加學習方向字段
ALTER TABLE `level` ADD COLUMN `direction` VARCHAR(100) DEFAULT '全棧開發' COMMENT '學習方向（前端開發、Java後端開發、軟件測試等）' AFTER `targetSalary`;

-- 添加索引
ALTER TABLE `level` ADD INDEX `idx_direction` (`direction`);

-- 驗證字段是否添加成功
DESC `level`;