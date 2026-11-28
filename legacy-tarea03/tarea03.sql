-- @Autor:           Angel Brito Segura
-- @Fecha creación:  16/09/2026
-- @Descripción:     Creación de la BD que se ocupará en la tarea (con usuario ROOT)
CREATE DATABASE IF NOT EXISTS tarea03;
USE tarea03;

CREATE TABLE country (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE subject (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    sex VARCHAR(20),
    dob DATE,
    email VARCHAR(100),
    section VARCHAR(50),
    country_id INT,
    first_attempt BOOLEAN,
    FOREIGN KEY (country_id) REFERENCES country(id)
);

-- Tabla intermedia para el listbox de selección múltiple (Subjects)
CREATE TABLE student_subject (
    student_id INT,
    subject_id INT,
    PRIMARY KEY (student_id, subject_id),
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subject(id) ON DELETE CASCADE
);

-- Tabla para almacenar las filas dinámicas de las asignaturas
CREATE TABLE asignatura (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    asignatura VARCHAR(100),
    semestre INT,
    profesor VARCHAR(100),
    creditos INT,
    salon VARCHAR(50),
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE
);

CREATE TABLE catalogo_asignatura (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     asignatura VARCHAR(100),
                                     semestre INT,
                                     profesor VARCHAR(100),
                                     creditos INT,
                                     salon VARCHAR(50)
);

INSERT INTO catalogo_asignatura (asignatura, semestre, profesor, creditos, salon) VALUES
                                                                                      ('Cálculo I', 1, 'Daniel', 12, 'P-103'),
                                                                                      ('Álgebra I', 2, 'Gustavo', 10, 'O-112'),
                                                                                      ('Geometría', 1, 'Martín', 10, 'P-114'),
                                                                                      ('Lógica', 3, 'Andres', 10, 'P-118'),
                                                                                      ('Programación', 4, 'Sofia', 10, 'O-123');

-- Insertar datos base para los combos
INSERT INTO country (name) VALUES ('Mexico'), ('USA'), ('Canada'), ('Spain'), ('Brazil');
INSERT INTO subject (name) VALUES ('Physics'), ('Chemistry'), ('Life Science'), ('Political Science');