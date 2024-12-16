CREATE TABLE recipes (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        diet VARCHAR(50),
                        daytime VARCHAR(50),
                        duration INT,
                        description TEXT
);

CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) NOT NULL,
                                     password VARCHAR(100) NOT NULL,
                                     email VARCHAR(100) NOT NULL
);

CREATE TABLE roles (
                       id INT PRIMARY KEY,
                       name VARCHAR(50) NOT NULL
);
