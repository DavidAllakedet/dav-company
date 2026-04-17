#!/bin/bash
echo "=== Testing MySQL Connection ==="

# Test MySQL connection
echo "1. Testing MySQL connection with devcore..."
mysql -u devcore -p2techjoyYY! -e "USE company_db; SELECT * FROM account;" 2>/dev/null && echo "✓ MySQL connection successful" || echo "✗ MySQL connection failed"

echo ""
echo "2. Deploying application..."
cp /Projets/TP-java/company/target/company.war /opt/tomcat9/webapps/company.war 2>/dev/null && echo "✓ WAR deployed" || echo "✗ WAR deployment failed"

echo ""
echo "3. Testing application..."
sleep 3
curl -s -o /dev/null -w "Homepage: %{http_code}\n" http://localhost:8080/company/

echo ""
echo "4. Testing login..."
curl -s -X POST http://localhost:8080/company/login \
  -d "email=admin&password=admin123" \
  -w "Login test: %{http_code}\n" \
  -o /dev/null

echo ""
echo "=== Setup Complete ==="
echo "If all tests pass, the application is ready!"
echo "Access: http://localhost:8080/company/"