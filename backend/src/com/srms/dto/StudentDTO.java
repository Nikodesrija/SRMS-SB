package com.srms.dto;

public class StudentDTO {

    private int id;
    private String name;
    private int age;
    private String department;
    private double cgpa;

    public StudentDTO(){}

    public StudentDTO(int id,String name,int age,String department,double cgpa){
        this.id=id;
        this.name=name;
        this.age=age;
        this.department=department;
        this.cgpa=cgpa;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age=age;
    }

    public String getDepartment(){
        return department;
    }

    public void setDepartment(String department){
        this.department=department;
    }

    public double getCgpa(){
        return cgpa;
    }

    public void setCgpa(double cgpa){
        this.cgpa=cgpa;
    }

    @Override
    public String toString(){

        return "{ \"id\": "+id+
                ", \"name\": \""+name+
                "\", \"age\": "+age+
                ", \"department\": \""+department+
                "\", \"cgpa\": "+cgpa+" }";
    }
}