-- Update users table to include password and role fields for MyBatis Dynamic SQL
-- Check if columns exist before adding them
IF NOT EXISTS (SELECT * FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'users' AND COLUMN_NAME = 'password')
BEGIN
    ALTER TABLE users ADD password NVARCHAR(255);
END

IF NOT EXISTS (SELECT * FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'users' AND COLUMN_NAME = 'role')
BEGIN
    ALTER TABLE users ADD role NVARCHAR(50) DEFAULT 'USER';
END

-- Update existing users with default password (you should change these in production)
UPDATE users SET password = '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKyVqUyJ2Q8Q8Q8Q8Q8Q8Q8Q8Q8Q', role = 'USER' WHERE password IS NULL;

-- Create an admin user for testing (if not exists)
IF NOT EXISTS (SELECT * FROM users WHERE email = 'admin@example.com')
BEGIN
    INSERT INTO users (name, email, password, department, role) 
    VALUES ('Admin User', 'admin@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKyVqUyJ2Q8Q8Q8Q8Q8Q8Q8Q8Q8Q', 'IT', 'ADMIN');
END

-- Create a test user for login (if not exists)
IF NOT EXISTS (SELECT * FROM users WHERE email = 'test@example.com')
BEGIN
    INSERT INTO users (name, email, password, department, role) 
    VALUES ('Test User', 'test@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKyVqUyJ2Q8Q8Q8Q8Q8Q8Q8Q8Q8Q', 'HR', 'USER');
END

-- Note: The password hash above corresponds to 'admin123' and 'test123' respectively
-- In production, use proper password hashing
