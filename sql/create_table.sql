-- 數據庫名：aiqa 00

-- 創建數據庫（如果不存在）
CREATE
DATABASE IF NOT EXISTS `aiqa` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE
`coder-test`;

-- 用戶表
CREATE TABLE `user`
(
    `id`         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主鍵',
    `username`   VARCHAR(50)  NOT NULL COMMENT '用戶名',
    `password`   VARCHAR(255) NOT NULL COMMENT '密碼（加密存儲）',
    `nickname`   VARCHAR(50) DEFAULT NULL COMMENT '用戶暱稱',
    `salary`     INT         DEFAULT 10000 COMMENT '當前薪資（單位：元/月）',
    `createTime` DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    `updateTime` DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    `isDelete`   TINYINT     DEFAULT 0 COMMENT '邏輯刪除（0-未刪除，1-已刪除）',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY          `idx_createTime` (`createTime`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用戶表';

-- 關卡表
CREATE TABLE `level`
(
    `id`           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主鍵',
    `levelName`    VARCHAR(200) NOT NULL COMMENT '關卡名稱',
    `levelDesc`    TEXT         NOT NULL COMMENT '關卡需求描述',
    `options`      TEXT         NOT NULL COMMENT '關卡選項（JSON格式存儲）',
    `difficulty`   VARCHAR(200) NOT NULL COMMENT '難度等級（簡單，中等，困難）',
    `targetSalary` INT      DEFAULT 10000 COMMENT '目標薪資範圍（用於難度匹配）',
    `createTime`   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    `updateTime`   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    `isDelete`     TINYINT  DEFAULT 0 COMMENT '邏輯刪除（0-未刪除，1-已刪除）',
    PRIMARY KEY (`id`),
    KEY            `idx_difficulty` (`difficulty`),
    KEY            `idx_targetSalary` (`targetSalary`),
    KEY            `idx_createTime` (`createTime`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='關卡表';

-- 用戶關卡表（記錄用戶闖關信息）
CREATE TABLE `user_level`
(
    `id`             BIGINT NOT NULL AUTO_INCREMENT COMMENT '主鍵',
    `userId`         BIGINT NOT NULL COMMENT '用戶ID',
    `levelId`        BIGINT NOT NULL COMMENT '關卡ID',
    `userOptions`    TEXT   NOT NULL COMMENT '用戶選擇的選項（JSON格式存儲）',
    `score`          INT      DEFAULT 0 COMMENT '得分（0-100分）',
    `comment`        TEXT     DEFAULT NULL COMMENT '評價',
    `salaryChange`   INT      DEFAULT 0 COMMENT '薪資變化（正數爲加薪，負數爲減薪）',
    `suggest`        TEXT     DEFAULT NULL COMMENT '公司投遞建議',
    `reason`         TEXT     DEFAULT NULL COMMENT '評分原因',
    `trueOptions`    TEXT     DEFAULT NULL COMMENT '正確選項（JSON格式存儲）',
    `standardAnswer` TEXT     DEFAULT NULL COMMENT '標準答案解析',
    `createTime`     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    `updateTime`     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    `isDelete`       TINYINT  DEFAULT 0 COMMENT '邏輯刪除（0-未刪除，1-已刪除）',
    PRIMARY KEY (`id`),
    KEY              `idx_userId` (`userId`),
    KEY              `idx_levelId` (`levelId`),
    KEY              `idx_score` (`score`),
    KEY              `idx_createTime` (`createTime`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用戶關卡表';