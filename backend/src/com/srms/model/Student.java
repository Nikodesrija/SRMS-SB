package com.srms.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Student {

    private int studentId;
    private int userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Date dateOfBirth;
    private String department;
    private int enrollmentYear;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Student(){}

    public Student(int studentId,String firstName,String lastName,String email,
                   String phone,Date dob,String department,int year,String status){

        this.studentId=studentId;
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.phone=phone;
        this.dateOfBirth=dob;
        this.department=department;
        this.enrollmentYear=year;
        this.status=status;
    }

    // Constructor for compatibility with StudentHandler and FileUtil
    public Student(int id, String name, int age, String department, double cgpa) {
        this.studentId = id;
        String[] nameParts = name.split(" ", 2);
        this.firstName = nameParts[0];
        this.lastName = nameParts.length > 1 ? nameParts[1] : "";
        this.department = department;
        this.status = "Active";
    }

    public int getStudentId(){ return studentId; }
    public void setStudentId(int studentId){ this.studentId=studentId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFirstName(){ return firstName; }
    public void setFirstName(String firstName){ this.firstName=firstName; }

    public String getLastName(){ return lastName; }
    public void setLastName(String lastName){ this.lastName=lastName; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email=email; }

    public String getPhone(){ return phone; }
    public void setPhone(String phone){ this.phone=phone; }

    public Date getDateOfBirth(){ return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth){ this.dateOfBirth=dateOfBirth; }

    public String getDepartment(){ return department; }
    public void setDepartment(String department){ this.department=department; }

    public int getEnrollmentYear(){ return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear){ this.enrollmentYear=enrollmentYear; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status=status; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    // Convenience methods for compatibility
    public int getId() { return studentId; }
    public void setId(int id) { this.studentId = id; }

    public String getName() { return firstName + " " + lastName; }
    public void setName(String name) { 
        String[] parts = name.split(" ", 2);
        this.firstName = parts[0];
        this.lastName = parts.length > 1 ? parts[1] : "";
    }

    public int getAge() { 
        if (dateOfBirth == null) return 0;
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate dob = dateOfBirth.toLocalDate();
        return java.time.temporal.ChronoUnit.YEARS.between(dob, today) > 0 ? 
               (int) java.time.temporal.ChronoUnit.YEARS.between(dob, today) : 0;
    }

    public double getCgpa() {
        // CGPA not stored in current model, returning 0.0
        return 0.0;
    }

    @Override
    public String toString() {
        return "{\"studentId\":" + studentId + 
               ",\"userId\":" + userId +
               ",\"firstName\":\"" + firstName + 
               "\",\"lastName\":\"" + lastName + 
               "\",\"email\":\"" + email + 
               "\",\"phone\":\"" + (phone != null ? phone : "") + 
               "\",\"dateOfBirth\":\"" + (dateOfBirth != null ? dateOfBirth : "") + 
               "\",\"department\":\"" + (department != null ? department : "") + 
               "\",\"enrollmentYear\":" + enrollmentYear + 
               ",\"status\":\"" + (status != null ? status : "") + "\"" +
               "}";
    }
}