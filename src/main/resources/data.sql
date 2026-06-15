MERGE INTO `t_user`(`username`, `password`, `email`, `birthday`, `avatar`, `role`) KEY(`username`)
VALUES('admin', '123456', 'admin@example.com', '2000-01-01',
       'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png', 'admin');

MERGE INTO `t_user`(`username`, `password`, `email`, `birthday`, `avatar`, `role`) KEY(`username`)
VALUES('zhangsan', '123456', 'zhangsan@example.com', '1998-05-15',
       'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png', 'user');

MERGE INTO `t_user`(`username`, `password`, `email`, `birthday`, `avatar`, `role`) KEY(`username`)
VALUES('lisi', '123456', 'lisi@example.com', '1999-08-20',
       'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png', 'user');

MERGE INTO `article`(`title`, `author`, `content`, `status`, `user_id`) KEY(`title`)
VALUES('Vue入门教程', '张三', 'Vue.js是一套用于构建用户界面的渐进式框架。', '已发布', 1);

MERGE INTO `article`(`title`, `author`, `content`, `status`, `user_id`) KEY(`title`)
VALUES('Element UI使用指南', '李四', 'Element UI是一个基于Vue 2.0的桌面端组件库。', '已发布', 1);

MERGE INTO `article`(`title`, `author`, `content`, `status`, `user_id`) KEY(`title`)
VALUES('JavaScript基础', '王五', 'JavaScript是Web开发中最重要的编程语言之一。', '草稿', 2);

MERGE INTO `article`(`title`, `author`, `content`, `status`, `user_id`) KEY(`title`)
VALUES('CSS响应式布局', '赵六', '响应式布局使得网页能够自适应不同设备屏幕。', '已发布', 1);

MERGE INTO `article`(`title`, `author`, `content`, `status`, `user_id`) KEY(`title`)
VALUES('SpringBoot入门', '孙七', 'Spring Boot让创建独立的Spring应用程序变得简单。', '草稿', 1);
