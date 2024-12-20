DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id INTEGER NOT NULL PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(100) NOT NULL,
                       email VARCHAR(100) NOT NULL,
                       role VARCHAR(100),
                       password VARCHAR(300),
                       CONSTRAINT username_unique UNIQUE (username),
                       CONSTRAINT email_unique UNIQUE (email)
);

DROP TABLE IF EXISTS recipes;

CREATE TABLE recipes (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(255) NOT NULL,
                         diet VARCHAR(50),
                         daytime VARCHAR(50),
                         duration INT,
                         description TEXT
);
