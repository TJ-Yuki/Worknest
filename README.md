Setup needed to run code in intellij before ko makalimutan:
get free premium jetbrains via tip gmail 
watch dis vid https://www.youtube.com/watch?v=9ntKSLLDeSs to get mysql, workbench and driver connector and how to use em
prolly need to make your own worknest db since locally stored sakin
# use the comand prompt (old)

CREATE DATABASE IF NOT EXISTS worknest;

USE worknest;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(100),
    date_joined DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE TABLE IF NOT EXISTS task_assignments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    task_name VARCHAR(100) NOT NULL,
    task_description VARCHAR(255),
    hourly_rate DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS task_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    task_id INT NOT NULL,
    employee_id INT NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME,
    FOREIGN KEY (task_id) REFERENCES task_assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS payroll (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    total_hours DECIMAL(10, 2) NOT NULL DEFAULT 0.0,
    total_wages DECIMAL(10, 2) NOT NULL DEFAULT 0.0,
    last_updated DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);


# updtated sql prompt for database
-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS worknest;
USE worknest;

-- Step 2: Create accounts table
CREATE TABLE accounts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    job VARCHAR(100) NOT NULL,
    birthdate DATE NOT NULL,
    description TEXT DEFAULT 'No description provided.'
);

-- Step 3: Create employees table
CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    position VARCHAR(100) NOT NULL,
    hire_date DATE NOT NULL,
    hourly_rate DECIMAL(10, 2) NOT NULL
);

-- Step 4: Create tasks table
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    task_name VARCHAR(100) NOT NULL,
    task_description TEXT,
    hourly_rate DECIMAL(10, 2) NOT NULL
);

-- Step 5: Create employee_task_assignments table
CREATE TABLE employee_task_assignments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    task_id INT NOT NULL,
    assigned_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);

-- Step 6: Create payroll table
CREATE TABLE payroll (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    task_id INT NOT NULL,
    hours_worked DECIMAL(10, 2) NOT NULL,
    total_payment DECIMAL(10, 2) AS (hours_worked * (SELECT hourly_rate FROM tasks WHERE tasks.id = task_id)) STORED,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);


fork and dl/copy paste my code
and ewn ko kung may nakalimutan na ako whahahahaa
