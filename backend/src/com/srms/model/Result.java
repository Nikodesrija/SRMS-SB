package com.srms.model;

import java.sql.Timestamp;

public class Result {
    private int resultId;
    private int enrollmentId;
    private String grade;
    private double gradePoints;
    private Timestamp createdAt;

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public double getGradePoints() {
        return gradePoints;
    }

    public void setGradePoints(double gradePoints) {
        this.gradePoints = gradePoints;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "{"
                + "\"resultId\":" + resultId
                + ",\"enrollmentId\":" + enrollmentId
                + ",\"grade\":\"" + (grade != null ? grade : "") + "\""
                + ",\"gradePoints\":" + gradePoints
                + "}";
    }
}

