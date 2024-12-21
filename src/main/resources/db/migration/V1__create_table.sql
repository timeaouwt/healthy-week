CREATE TABLE users (
                       id INTEGER NOT NULL PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(100) NOT NULL,
                       email VARCHAR(100) NOT NULL,
                       role VARCHAR(100),
                       password VARCHAR(300)
);

DROP TABLE IF EXISTS recipes CASCADE;
DROP TABLE IF EXISTS menu_table CASCADE;

CREATE TABLE menu_table (
                            id BIGINT PRIMARY KEY AUTO_INCREMENT,
                            diet VARCHAR(255),
                            date DATE,
                            user_id BIGINT,
                            FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE recipes (
                         id INTEGER PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(255),
                         diet VARCHAR(255),
                         daytime VARCHAR(255),
                         duration INTEGER,
                         description TEXT,
                         menu_table_id BIGINT,
                         FOREIGN KEY (menu_table_id) REFERENCES menu_table(id)
);