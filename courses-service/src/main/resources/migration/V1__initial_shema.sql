CREATE SCHEMA IF NOT EXISTS online_courses;

CREATE TABLE online_courses.roles (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL
);
CREATE TABLE online_courses.addresses (
                    id SERIAL PRIMARY KEY,
                    region VARCHAR(255) NOT NULL,
                    city VARCHAR(255) NOT NULL,
                    street VARCHAR(255) NOT NULL,
                    house_number INTEGER NOT NULL,
                    littera VARCHAR(1) NULL
);
CREATE TABLE online_courses.passport_datas (
                    id SERIAL PRIMARY KEY,
                    passport_series VARCHAR(4) NOT NULL,
                    passport_number VARCHAR(6) NOT NULL,
                    issued_by VARCHAR(255) NOT NULL,
                    issued_date DATE NOT NULL
);
CREATE TABLE online_courses.users (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    patronymic VARCHAR(255) NULL,
                    surname VARCHAR(255) NOT NULL,
                    login VARCHAR(255) NOT NULL,
                    email VARCHAR(255) UNIQUE NOT NULL,
                    password VARCHAR(255) NOT NULL,
                    photo VARCHAR(255) NULL ,
                    phone_number VARCHAR(12) NULL,
                    passport_data_id BIGINT UNIQUE NOT NULL ,
                    role_id BIGINT NOT NULL,
                    address_id BIGINT NOT NULL,
                    FOREIGN KEY (role_id) REFERENCES online_courses.roles(id) ON DELETE CASCADE,
                    FOREIGN KEY (passport_data_id) REFERENCES online_courses.passport_datas(id) ON DELETE CASCADE,
                    FOREIGN KEY (address_id) REFERENCES online_courses.addresses(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.students (
                    id SERIAL PRIMARY KEY,
                    user_id BIGINT NOT NULL,
                    enrollment_date DATE NOT NULL,
                    FOREIGN KEY (user_id) REFERENCES online_courses.users(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.groups (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    student_id BIGINT NOT NULL,
                    FOREIGN KEY (student_id) REFERENCES online_courses.students(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.courses (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    description TEXT NOT NULL,
                    price INTEGER NOT NULL,
                    duration INTEGER NOT NULL
);
CREATE TABLE online_courses.teachers (
                    id SERIAL PRIMARY KEY,
                    user_id BIGINT NOT NULL,
                    qualification VARCHAR(255) NOT NULL,
                    specialization VARCHAR(255) NOT NULL,
                    stage INTEGER NOT NULL,
                    FOREIGN KEY (user_id) REFERENCES online_courses.users(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.disciplines (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL,
                    teacher_id BIGINT NOT NULL,
                    course_id BIGINT NOT NULL,
                    study_hours INTEGER NOT NULL,
                    FOREIGN KEY (course_id) REFERENCES online_courses.courses(id) ON DELETE CASCADE,
                    FOREIGN KEY (teacher_id) REFERENCES online_courses.teachers(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.grades (
                    id SERIAL PRIMARY KEY,
                    grade INTEGER NOT NULL UNIQUE
);
CREATE TABLE online_courses.lesson_types (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(255) NOT NULL UNIQUE
);
CREATE TABLE online_courses.timetables (
                    id SERIAL PRIMARY KEY,
                    date DATE NOT NULL UNIQUE
);
CREATE TABLE online_courses.lessons (
                    id SERIAL PRIMARY KEY,
                    discipline_id BIGINT NOT NULL,
                    lesson_type_id BIGINT NOT NULL,
                    timetable_id BIGINT NOT NULL,
                    group_id BIGINT NOT NULL,
                    start_time TIME NOT NULL,
                    end_time TIME NOT NULL,
                    FOREIGN KEY (discipline_id) REFERENCES online_courses.disciplines(id) ON DELETE CASCADE,
                    FOREIGN KEY (lesson_type_id) REFERENCES online_courses.lesson_types(id) ON DELETE CASCADE,
                    FOREIGN KEY (timetable_id) REFERENCES online_courses.timetables(id) ON DELETE CASCADE,
                    FOREIGN KEY (group_id) REFERENCES online_courses.groups(id) ON DELETE CASCADE
);
CREATE TABLE online_courses.performance (
                    id SERIAL PRIMARY KEY,
                    student_id BIGINT NOT NULL,
                    lesson_id BIGINT NOT NULL,
                    grade_id BIGINT NOT NULL,
                    presence VARCHAR(16) NOT NULL CHECK (presence IN ('Присутствовал(а)', 'Отсутствовал(а)', 'Болел(а)')),
                    FOREIGN KEY (student_id) REFERENCES online_courses.students(id) ON DELETE CASCADE,
                    FOREIGN KEY (lesson_id) REFERENCES online_courses.lessons(id) ON DELETE CASCADE,
                    FOREIGN KEY (grade_id) REFERENCES online_courses.grades(id) ON DELETE CASCADE
);
