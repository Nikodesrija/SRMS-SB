package com.srms.model;

import java.sql.Timestamp;

public class Course {
    private int courseId;
    private String courseName;
    private String courseCode;
    private int credits;
    private String department;
    private Timestamp createdAt;
    private Integer staffId;
    private String instructorName;

    public Course() {
    }

    public Course(int courseId, String courseName, String courseCode, int credits, String department) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
        this.department = department;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getStaffId() {
        return staffId;
    }

    public void setStaffId(Integer staffId) {
        this.staffId = staffId;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    @Override
    public String toString() {
        return "{\"courseId\":" + courseId + 
               ",\"courseName\":\"" + courseName + 
               "\",\"courseCode\":\"" + courseCode + 
               "\",\"credits\":" + credits + 
               ",\"department\":\"" + department + "\"" +
               ",\"staffId\":" + (staffId != null ? staffId : "null") +
               ",\"instructorName\":\"" + (instructorName != null ? instructorName : "") + "\"" +
               "}";
    }
}
