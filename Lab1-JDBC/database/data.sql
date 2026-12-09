USE hanan_students_db;

INSERT INTO students (student_id, first_name, last_name, grade) VALUES
(1001, 'Abel', 'Tesfaye', 87.50),
(1002, 'Mimi', 'Kebede', 91.00),
(1003, 'Dawit', 'Bekele', 78.25),
(1004, 'Sara', 'Hailu', 94.00),
(1005, 'Nahom', 'Tadesse', 82.75),
(1006, 'Liya', 'Mekonnen', 89.50),
(1007, 'Samuel', 'Alemu', 76.00),
(1008, 'Hana', 'Getachew', 93.25),
(1009, 'Yonas', 'Worku', 85.00),
(1010, 'Ruth', 'Girma', 90.50),
(1011, 'Meron', 'Assefa', 88.00)
ON DUPLICATE KEY UPDATE
first_name = VALUES(first_name),
last_name = VALUES(last_name),
grade = VALUES(grade);
