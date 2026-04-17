-- MySQL Setup with devcore user only
-- Connect as devcore: mysql -u devcore -p
-- Password: 2techjoyYY!

-- Create database (devcore user should have privileges)
CREATE DATABASE IF NOT EXISTS company_db;

-- Switch to the database
USE company_db;

-- Create account table
CREATE TABLE IF NOT EXISTS account (
    username VARCHAR(200) PRIMARY KEY,
    password VARCHAR(210) NOT NULL
);

-- Insert test users
INSERT INTO account (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';

INSERT INTO account (username, password) VALUES ('devcore', '2techjoyYY!')
ON DUPLICATE KEY UPDATE password = '2techjoyYY!';

-- Verify data
SELECT * FROM account;