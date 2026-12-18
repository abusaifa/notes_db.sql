CREATE DATABASE IF NOT EXISTS notes_db;
USE notes_db;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255)
);

CREATE TABLE notes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255),
    description VARCHAR(500),
    user_id INT NOT NULL,
    CONSTRAINT fk_notes_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
);

INSERT INTO users (first_name, last_name, email, password)
VALUES ('Adham', 'Ali', 'adham@test.com', '1234');
