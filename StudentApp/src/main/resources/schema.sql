-- Run this SQL script in PostgreSQL to set up the database

-- Create the database (run this separately if needed)
-- CREATE DATABASE studentdb;

-- Create the students table
CREATE TABLE IF NOT EXISTS students (
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(150) NOT NULL UNIQUE,
    course   VARCHAR(100) NOT NULL
);

-- Optional: Insert sample data for testing
INSERT INTO students (name, email, course) VALUES
    ('Rahul Sharma',   'rahul@example.com',   'Computer Science'),
    ('Priya Patel',    'priya@example.com',    'Data Science'),
    ('Amit Verma',     'amit@example.com',     'Cyber Security');
