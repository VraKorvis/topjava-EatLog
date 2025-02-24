DELETE FROM user_role;
DELETE FROM users;
DELETE FROM meals;

ALTER SEQUENCE global_seq RESTART WITH 100000;

INSERT INTO users (name, email, password)
VALUES ('User', 'user@yandex.ru', 'password'),
       ('Admin', 'admin@gmail.com', 'admin'),
       ('Guest', 'guest@gmail.com', 'guest');

INSERT INTO user_role (role, user_id)
VALUES ('USER', 100000),
       ('ADMIN', 100001);

INSERT INTO meals (calories, date_time, description, user_id)
VALUES (500, '2023-10-01 08:00:00', 'Завтрак', 100000),
       (800, '2023-10-01 13:00:00', 'Обед', 100000),
       (600, '2023-10-01 20:00:00', 'Ужин', 100001);