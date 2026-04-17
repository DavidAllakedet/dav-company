#!/bin/bash
echo "=== MySQL Setup Script ==="
echo ""
echo "Run these commands manually or with proper MySQL access:"
echo ""
echo "1. Connect to MySQL as root:"
echo "   mysql -u root -p"
echo ""
echo "2. Execute these SQL commands:"
echo ""
cat << 'EOF'
CREATE DATABASE IF NOT EXISTS company_db;
CREATE USER IF NOT EXISTS 'devcore'@'localhost' IDENTIFIED BY '2techjoyYY!';
GRANT ALL PRIVILEGES ON company_db.* TO 'devcore'@'localhost';

USE company_db;
CREATE TABLE IF NOT EXISTS account (
    username VARCHAR(200) PRIMARY KEY,
    password VARCHAR(210) NOT NULL
);

INSERT INTO account (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';

INSERT INTO account (username, password) VALUES ('devcore', '2techjoyYY!')
ON DUPLICATE KEY UPDATE password = '2techjoyYY!';

FLUSH PRIVILEGES;
SELECT User, Host FROM mysql.user WHERE User = 'devcore';
EOF
echo ""
echo "3. Test connection:"
echo "   mysql -u devcore -p company_db -e 'SELECT * FROM account;'"
echo ""
echo "4. After setup, restart the application:"
echo "   cd /Projets/TP-java/company && ./restart.sh"