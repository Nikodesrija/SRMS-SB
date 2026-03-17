# Database Setup & Data Insertion Guide

## Prerequisites
- MySQL installed and running
- Database `srms_db` created
- All tables created with the schema provided

---

## Option 1: Insert Data Using MySQL CLI

### Step 1: Login to MySQL
```bash
mysql -u root -p
```
Enter password: `Sri@123`

### Step 2: Select Database
```sql
USE srms_db;
```

### Step 3: Run the SQL Insert Script
Copy and paste the contents from `insert_data.sql` in MySQL shell

Or run directly:
```bash
mysql -u root -pSri@123 srms_db < insert_data.sql
```

---

## Option 2: Insert Data Using MySQL Workbench

1. Open MySQL Workbench
2. Connect to your MySQL server
3. Open the `insert_data.sql` file
4. Execute it (Ctrl+Shift+Enter or Execute from menu)

---

## Option 3: Insert Data Programmatically (Java)

A helper class `DataInitializer.java` can be used to insert data programmatically.

### Usage:
```java
DataInitializer initializer = new DataInitializer();
initializer.initializeData();
```

---

## Verify Inserted Data

After inserting, verify the data by running these queries:

### Check Users
```sql
SELECT * FROM users;
```

Expected Output: 9 users (2 admins, 2 staff, 5 students)

### Check Courses
```sql
SELECT * FROM courses;
```

Expected Output: 10 courses

### Check Students
```sql
SELECT * FROM students;
```

Expected Output: 5 students

### Check Enrollments with Student and Course Names
```sql
SELECT 
    e.enrollment_id,
    CONCAT(s.first_name, ' ', s.last_name) as student_name,
    c.course_code,
    c.course_name,
    e.semester,
    e.grade
FROM enrollments e
JOIN students s ON e.student_id = s.student_id
JOIN courses c ON e.course_id = c.course_id;
```

---

## Test Login Credentials

After data insertion, you can login with these credentials:

### Admin Login
- **Username:** admin1
- **Password:** pass123
- **Role:** Admin

### Staff Login
- **Username:** staff1
- **Password:** pass123
- **Role:** Staff

### Student Login
- **Username:** student1
- **Password:** pass123
- **Role:** Student

---

## Data Summary

### Users (9 total)
- 2 Admin users (admin1, admin2)
- 2 Staff users (staff1, staff2)
- 5 Student users (student1-student5)

### Courses (10 total)
- 5 Computer Science courses
- 2 Mathematics courses
- 1 Physics course
- 1 Chemistry course
- 1 English course

### Students (5 total)
- All from different departments
- Enrolled in 2022
- All with "Active" status

### Enrollments (12 total)
- Various semester enrollments (Fall 2023, Spring 2024)
- Grades assigned to all enrollments
- Mixed performance across students

---

## Troubleshooting

### Error: Table doesn't exist
- Make sure you created all tables before inserting data
- Run the schema creation script first

### Error: Duplicate entry
- The insert_data.sql will fail if data already exists
- Delete existing data with: `TRUNCATE TABLE table_name;`
- Order matters: Delete enrollments → students → courses → users

### Error: Foreign key constraint fails
- Make sure courses exist before enrolling students
- Ensure students exist before creating enrollments

---

## Clear All Data (if needed)

Run in this order:
```sql
TRUNCATE TABLE enrollments;
TRUNCATE TABLE students;
TRUNCATE TABLE courses;
TRUNCATE TABLE users;
```

Or with safer approach:
```sql
DELETE FROM enrollments;
DELETE FROM students;
DELETE FROM courses;
DELETE FROM users;
```

---

## Code Changes Made

### Updated Model Classes:
- ✅ `Course.java` - Added credits, department, createdAt
- ✅ `Enrollment.java` - Added createdAt
- ✅ `User.java` - Added createdAt
- ✅ `Student.java` - Already complete

### Updated Repository Classes:
- ✅ `CourseRepository.java` - Maps all fields from DB
- ✅ `EnrollmentRepository.java` - Maps all fields from DB
- ✅ `UserRepository.java` - Maps all fields from DB
- ✅ `StudentRepository.java` - Maps all fields from DB

---

## Next Steps

1. ✅ Run the insert_data.sql script
2. ✅ Verify data in database
3. ✅ Start Java backend (ServerApp)
4. ✅ Start frontend (Live Server)
5. ✅ Login with provided credentials
6. ✅ Test all three dashboards (Student, Staff, Admin)
