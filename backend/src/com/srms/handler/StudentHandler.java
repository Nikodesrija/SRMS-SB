package com.srms.handler;

import com.srms.model.Student;
import com.srms.service.StudentService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.util.List;

public class StudentHandler implements HttpHandler {

    private final StudentService service = new StudentService();

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();
        String response = "";

        try {

           if(method.equalsIgnoreCase("GET")){

                List<Student> students = service.getStudents();
                StringBuilder json = new StringBuilder("[");
                
                for(int i=0;i<students.size();i++){
                    json.append(students.get(i).toString());
                    if(i < students.size()-1){
                        json.append(",");
                    }
                }
                json.append("]");
                response = json.toString();
            }

            else if(method.equalsIgnoreCase("POST")){

                InputStreamReader isr =
                        new InputStreamReader(exchange.getRequestBody(),"utf-8");

                BufferedReader br = new BufferedReader(isr);
                String body = br.readLine();

                String[] data = body.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String dept = data[3];
                double cgpa = Double.parseDouble(data[4]);

                Student s = new Student(id, name, age, dept, cgpa);

                service.addStudent(s);

                response = "Student Added";
            }

        } catch(Exception e){
            response = e.getMessage();
        }

        exchange.getResponseHeaders().add("Access-Control-Allow-Origin","*");

        exchange.sendResponseHeaders(200,response.getBytes().length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }
}