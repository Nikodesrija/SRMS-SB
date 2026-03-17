package com.srms.controller;

import com.srms.service.StudentService;
import com.srms.model.Student;
import com.srms.util.CORSUtil;
import com.srms.util.JsonUtil;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class StudentController implements HttpHandler {

    private final StudentService service=new StudentService();

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        try {
            // Handle CORS preflight request
            if (CORSUtil.handleCORSPreflight(exchange)) {
                return;
            }
        } catch (Exception e) {
            CORSUtil.addCORSHeaders(exchange);
            exchange.sendResponseHeaders(200, 0);
            return;
        }

        String response = "";
        int statusCode = 200;

        try{

            String method = exchange.getRequestMethod();

            if("GET".equalsIgnoreCase(method)){
                URI uri = exchange.getRequestURI();
                String query = uri.getRawQuery();
                if (query != null && query.contains("username=")) {
                    String username = getQueryParam(query, "username");
                    Student s = service.getByUsername(username);
                    if (s == null) {
                        statusCode = 404;
                        response = "{\"success\":false,\"message\":\"Student profile not found\"}";
                    } else {
                        response = "{\"success\":true,\"data\":" + s.toString() + "}";
                    }
                } else {
                    response = JsonUtil.toJson(service.getStudents());
                }
            }
            else if ("POST".equalsIgnoreCase(method)) {
                // Create new student (x-www-form-urlencoded body)
                String body = readBody(exchange);
                Student s = buildStudentFromForm(body, false);
                service.addStudent(s);
                response = "{\"success\":true,\"message\":\"Student added successfully\"}";
            }
            else if ("PUT".equalsIgnoreCase(method)) {
                // Update existing student
                String body = readBody(exchange);
                Student s = buildStudentFromForm(body, true);
                service.updateStudent(s);
                response = "{\"success\":true,\"message\":\"Student updated successfully\"}";
            }
            else if ("DELETE".equalsIgnoreCase(method)) {
                // Delete by id from query string: /students?id=123
                URI uri = exchange.getRequestURI();
                String query = uri.getRawQuery();
                int id = getIdFromQuery(query);
                service.deleteStudent(id);
                response = "{\"success\":true,\"message\":\"Student deleted successfully\"}";
            } else {
                statusCode = 405;
                response = "{\"success\":false,\"message\":\"Method not allowed\"}";
            }

        }catch(Exception e){
            statusCode = 500;
            response = "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}";
        }

        CORSUtil.addCORSHeaders(exchange);
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);

        try (OutputStream os=exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }

    private String readBody(HttpExchange exchange) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        }
    }

    // Parse x-www-form-urlencoded string into Student
    private Student buildStudentFromForm(String body, boolean requireId) {
        String[] pairs = body.split("&");
        Student s = new Student();

        for (String pair : pairs) {
            if (pair.isEmpty()) continue;
            String[] kv = pair.split("=", 2);
            String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String value = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";

            switch (key) {
                case "studentId":
                    if (!value.isEmpty()) {
                        s.setStudentId(Integer.parseInt(value));
                    }
                    break;
                case "firstName":
                    s.setFirstName(value);
                    break;
                case "lastName":
                    s.setLastName(value);
                    break;
                case "email":
                    s.setEmail(value);
                    break;
                case "phone":
                    s.setPhone(value);
                    break;
                case "department":
                    s.setDepartment(value);
                    break;
                case "enrollmentYear":
                    if (!value.isEmpty()) {
                        s.setEnrollmentYear(Integer.parseInt(value));
                    }
                    break;
                case "status":
                    s.setStatus(value);
                    break;
                default:
                    break;
            }
        }

        if (requireId && s.getStudentId() == 0) {
            throw new IllegalArgumentException("studentId is required for update");
        }

        // Default values
        if (s.getStatus() == null || s.getStatus().isEmpty()) {
            s.setStatus("Active");
        }

        return s;
    }

    private int getIdFromQuery(String query) {
        if (query == null || query.isEmpty()) {
            throw new IllegalArgumentException("Missing id parameter");
        }
        String[] pairs = query.split("&");
        for (String pair : pairs) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2 && kv[0].equals("id")) {
                return Integer.parseInt(kv[1]);
            }
        }
        throw new IllegalArgumentException("id parameter not found");
    }

    private String getQueryParam(String query, String name) {
        if (query == null || query.isEmpty()) return null;
        String[] pairs = query.split("&");
        for (String pair : pairs) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2 && kv[0].equals(name)) {
                return URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
            }
        }
        return null;
    }
}