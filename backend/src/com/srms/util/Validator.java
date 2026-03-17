package com.srms.util;

public class Validator {

    public static boolean validateName(String name){
        return name != null && name.trim().length() >= 2;
    }

    public static boolean validateAge(int age){
        return age >= 16 && age <= 60;
    }

    public static boolean validateCgpa(double cgpa){
        return cgpa >= 0 && cgpa <= 10;
    }

    public static boolean validateDepartment(String dept){
        return dept != null && !dept.isEmpty();
    }
}