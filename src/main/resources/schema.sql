CREATE TABLE IF NOT EXISTS `t_user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100),
    `birthday` VARCHAR(20),
    `avatar` VARCHAR(255),
    `role` VARCHAR(20) DEFAULT 'user',
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `article` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `author` VARCHAR(50),
    `content` TEXT,
    `status` VARCHAR(20) DEFAULT '草稿',
    `user_id` BIGINT,
    `create_time` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
