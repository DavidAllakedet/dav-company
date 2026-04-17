-- MySQL Setup Script for devcore user
-- Run with: sudo mysql < mysql_setup.sql

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS company_db;

-- Create devcore user with password
CREATE USER IF NOT EXISTS 'devcore'@'localhost' IDENTIFIED BY '2techjoyYY!';
GRANT ALL PRIVILEGES ON company_db.* TO 'devcore'@'localhost';

-- Create account table
USE company_db;
CREATE TABLE IF NOT EXISTS account (
    username VARCHAR(200) PRIMARY KEY,
    password VARCHAR(210) NOT NULL
);

-- Insert test user
INSERT INTO account (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';

INSERT INTO account (username, password) VALUES ('devcore', '2techjoyYY!')
ON DUPLICATE KEY UPDATE password = '2techjoyYY!';

-- Flush privileges
FLUSH PRIVILEGES;

-- Show created users
SELECT User, Host FROM mysql.user WHERE User = 'devcore';