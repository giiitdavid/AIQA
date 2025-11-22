-- 爲 user_level 表添加推薦面試題字段 03
ALTER TABLE user_level
    ADD COLUMN recommendedQuestions TEXT COMMENT '推薦面試題' AFTER standardAnswer;