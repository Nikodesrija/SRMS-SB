package com.srms.util;

import com.srms.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private static final String FILE_PATH="students.txt";

    public static void saveStudents(List<Student> students){

        try(BufferedWriter writer=new BufferedWriter(
                    new FileWriter(FILE_PATH)
            )){

            for(Student s:students){

                writer.write(
                        s.getId()+","+
                        s.getName()+","+
                        s.getAge()+","+
                        s.getDepartment()+","+
                        s.getCgpa()
                );

                writer.newLine();
            }

        }catch(IOException e){
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents(){

        List<Student> students=new ArrayList<>();

        try{

            File file=new File(FILE_PATH);

            if(!file.exists())
                return students;

            try(BufferedReader reader=new BufferedReader(
                    new FileReader(FILE_PATH)
            )){

                String line;

                while((line=reader.readLine())!=null){

                    String[] data=line.split(",");

                    Student s=new Student(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            Double.parseDouble(data[4])
                    );

                    students.add(s);
                }
            }

        }catch(IOException e){
            System.err.println("Error loading students: " + e.getMessage());
        }

        return students;
    }
}