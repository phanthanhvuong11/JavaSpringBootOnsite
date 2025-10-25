#!/bin/bash

# Test Authentication API
echo "Testing Authentication API..."
echo "================================"

# Base URL
BASE_URL="http://localhost:8080"

# Test login
echo "1. Testing login endpoint..."
LOGIN_RESPONSE=$(curl -s -X POST $BASE_URL/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "test123"
  }')

echo "Login Response:"
echo $LOGIN_RESPONSE | jq '.'

# Extract token from response
TOKEN=$(echo $LOGIN_RESPONSE | jq -r '.data.token')

if [ "$TOKEN" != "null" ] && [ "$TOKEN" != "" ]; then
    echo ""
    echo "2. Testing protected endpoint with JWT token..."
    
    # Test protected endpoint
    USERS_RESPONSE=$(curl -s -X GET $BASE_URL/api/users \
      -H "Authorization: Bearer $TOKEN")
    
    echo "Users Response:"
    echo $USERS_RESPONSE | jq '.'
    
    echo ""
    echo "3. Testing token validation..."
    
    # Test token validation
    VALIDATE_RESPONSE=$(curl -s -X POST $BASE_URL/api/auth/validate \
      -H "Authorization: Bearer $TOKEN")
    
    echo "Token Validation Response:"
    echo $VALIDATE_RESPONSE | jq '.'
    
else
    echo "Login failed - no token received"
fi

echo ""
echo "================================"
echo "API testing completed!"
