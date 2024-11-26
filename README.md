Setup needed to run code in intellij before ko makalimutan:
get free premium jetbrains via tip gmail 
watch dis vid https://www.youtube.com/watch?v=9ntKSLLDeSs to get mysql, workbench and driver connector and how to use em
prolly need to make your own worknest db since locally stored sakin
# use the comand prompt (fin)


-- Create a new database
CREATE DATABASE worknest;

-- Switch to the new database
USE worknest;

-- Create the users table (for login system)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);


-- Create the employees table
CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(100) NOT NULL,
    date_joined DATE NOT NULL,
    total_salary DECIMAL(10, 2) DEFAULT 0.00
);

-- Create the tasks table
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    task_name VARCHAR(100) NOT NULL,
    task_description TEXT,
    fixed_rate DECIMAL(10, 2) NOT NULL
);

-- Create the employee_tasks table (many-to-many relationship between employees and tasks)
CREATE TABLE employee_task_assignments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    task_id INT NOT NULL,
    is_completed BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE
);


fork and dl/copy paste my code
and ewn ko kung may nakalimutan na ako whahahahaa
