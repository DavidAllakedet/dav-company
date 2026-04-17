-- Script to create a test user in the local database
-- Run this in MySQL: mysql -u root -p company_db < create_user.sql

-- Create the account table if it doesn't exist
CREATE TABLE IF NOT EXISTS account (
    username VARCHAR(200) PRIMARY KEY,
    password VARCHAR(210) NOT NULL
);

-- Insert a test user (username: admin, password: admin123)
INSERT INTO account (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';

-- Or create a custom user:
-- INSERT INTO account (username, password) VALUES ('your_username', 'your_password');