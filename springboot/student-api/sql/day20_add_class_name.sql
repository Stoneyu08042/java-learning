-- 为已有 students 表补充班级字段并设置初始班级。
-- 先确认 class_name 字段不存在，再执行本文件。

USE java_learning;

ALTER TABLE students
ADD COLUMN class_name VARCHAR(50)
NOT NULL DEFAULT '一班'
AFTER name;

UPDATE students SET class_name = '二班' WHERE id = 2;
UPDATE students SET class_name = '三班' WHERE id = 4;
UPDATE students SET class_name = '二班' WHERE id = 5;
UPDATE students SET class_name = '一班' WHERE id = 6;
UPDATE students SET class_name = '三班' WHERE id = 7;
UPDATE students SET class_name = '二班' WHERE id = 8;
