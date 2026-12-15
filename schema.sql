CREATE DATABASE IF NOT EXISTS employee_management;
USE employee_management;

CREATE TABLE IF NOT EXISTS users (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL          -- BCrypt hash
);

CREATE TABLE IF NOT EXISTS employees (
    employee_id  VARCHAR(20)   PRIMARY KEY,
    name         VARCHAR(100)  NOT NULL,
    email        VARCHAR(100)  NOT NULL UNIQUE,
    phone        VARCHAR(15)   NOT NULL,
    department   VARCHAR(50)   NOT NULL,
    designation  VARCHAR(50)   NOT NULL,
    salary       DECIMAL(12,2) NOT NULL,
    joining_date DATE          NOT NULL,
    address      VARCHAR(255)  NOT NULL
);
-- The admin user (admin / Admin@123) is created automatically with a BCrypt
-- hash by DataInitializer the first time the app starts.
