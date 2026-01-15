CREATE DATABASE attendance_db;
CREATE TABLE Employee2(emp_id int, emp_name varchar(50), department varchar(30));
CREATE TABLE Attendance(attendance_id int, emp_id int, attendance_date date, is_present boolean);
INSERT INTO Employee2 VALUE(11, 'shravani', 'computer'),(12, 'vaishnavi', 'electrical');
INSERT INTO Attendance VALUES(01, 11, '2026-01-13', true),(02, 12, '2026-01-13', false);
SELECT * FROM Attendance;