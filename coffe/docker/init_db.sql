-- создаём базу
CREATE DATABASE coffee_db;

-- подключаемся к созданной базе (это нужно запускать отдельно, в скрипте обычно делается клиентом)
\c coffee_db

-- создаём пользователя
CREATE USER coffe WITH PASSWORD 'coffe,.-';

-- выдаём все права на базу и назначаем владельцем
ALTER DATABASE coffee_db OWNER TO coffe;

-- создаём схему coffee_schema (можешь поменять название)
CREATE SCHEMA dev AUTHORIZATION coffe;

-- выдаём права на схему (опционально, если нужно)
GRANT ALL ON SCHEMA dev TO coffe;