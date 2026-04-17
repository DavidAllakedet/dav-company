#!/bin/bash
echo "=== MySQL Setup with devcore user ==="
echo ""
echo "1. Connect as devcore:"
echo "   mysql -u devcore -p"
echo "   Password: 2techjoyYY!"
echo ""
echo "2. Execute these SQL commands:"
echo ""
cat << 'EOF'
CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;

CREATE TABLE IF NOT EXISTS account (
    username VARCHAR(200) PRIMARY KEY,
    password VARCHAR(210) NOT NULL
);

INSERT INTO account (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password = 'admin123';

INSERT INTO account (username, password) VALUES ('devcore', '2techjoyYY!')
ON DUPLICATE KEY UPDATE password = '2techjoyYY!';

SELECT * FROM account;
EOF
echo ""
echo "3. Test the connection:"
echo "   mysql -u devcore -p company_db -e 'SELECT * FROM account;'"
echo ""
echo "4. Restart the application:"
echo "   cd /Projets/TP-java/company && ./restart.sh"