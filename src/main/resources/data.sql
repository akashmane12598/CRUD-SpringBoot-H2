INSERT INTO student (first_name, last_name, email)
VALUES
('John', 'Doe', 'john.doe@example.com'),
('Mary', 'Smith', 'mary.smith@example.com');

INSERT INTO teacher (first_name, last_name, email, subject)
VALUES
('Robert', 'Brown', 'robert.brown@example.com', 'Math'),
('Linda', 'Wilson', 'linda.wilson@example.com', 'Science');

INSERT INTO student_teacher (student_id, teacher_id)
VALUES
(1, 1),
(1, 2),
(2, 2);