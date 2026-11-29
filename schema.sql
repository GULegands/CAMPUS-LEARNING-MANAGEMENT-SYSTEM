CREATE DATABASE IF NOT EXISTS edujar_db;
USE edujar_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('STUDENT', 'INSTRUCTOR') NOT NULL DEFAULT 'STUDENT'
);

CREATE TABLE IF NOT EXISTS courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(180) NOT NULL,
    category VARCHAR(80) NOT NULL,
    instructor_name VARCHAR(120) NOT NULL,
    lessons_count INT NOT NULL DEFAULT 20,
    rating DOUBLE NOT NULL DEFAULT 4.8,
    seats_available INT NOT NULL DEFAULT 50,
    banner_theme VARCHAR(40) NOT NULL DEFAULT 'violet'
);

CREATE TABLE IF NOT EXISTS enrollments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    course_id INT NOT NULL,
    enrolled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uq_user_course (user_id, course_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

INSERT INTO users (full_name, email, password_hash, role) VALUES
('Alex Rivera', 'student@edujar.io', 'pass123', 'STUDENT'),
('Elena Rostova', 'instructor@edujar.io', 'pass123', 'INSTRUCTOR')
ON DUPLICATE KEY UPDATE email = email;

INSERT INTO courses (title, category, instructor_name, lessons_count, rating, seats_available, banner_theme) VALUES
('Python for Financial Analysis Next and Algorithmic Trading', 'Finance', 'Elena Rostova', 42, 4.9, 30, 'violet'),
('Full-Stack Java & Cloud Architecture Bootcamp', 'Development', 'Marcus Vance', 56, 4.8, 25, 'cyan'),
('Applied Data Science & Machine Learning Studio', 'Data Science', 'Priya Nair', 38, 4.9, 40, 'amber'),
('UI/UX Design Systems & Interactive Prototyping', 'Design', 'Liam Mercer', 28, 4.7, 35, 'rose'),
('DevOps, Docker & Kubernetes in Production', 'Cloud', 'Noah Kim', 34, 4.8, 20, 'emerald'),
('SQL Performance Tuning & Database Internals', 'Data Science', 'Elena Rostova', 24, 4.9, 45, 'indigo')
ON DUPLICATE KEY UPDATE title = title;
