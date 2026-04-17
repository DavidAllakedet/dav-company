#!/bin/bash
echo "=== Testing Login with Username ==="
echo ""
echo "Testing with username 'admin' and password 'admin123'..."
echo ""

# Test login POST
curl -s -X POST http://localhost:8080/company/login \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "username=admin&password=admin123" \
  -w "\nHTTP Code: %{http_code}\nLocation: %{redirect_url}\n" \
  -o /dev/null

echo ""
echo "Testing with username 'devcore' and password '2techjoyYY!'..."
echo ""

# Test login POST with devcore
curl -s -X POST http://localhost:8080/company/login \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "username=devcore&password=2techjoyYY!" \
  -w "\nHTTP Code: %{http_code}\nLocation: %{redirect_url}\n" \
  -o /dev/null