package com.srms.controller;

import com.srms.model.Course;
import com.srms.service.CourseService;
import com.srms.util.CORSUtil;
import com.srms.util.JsonUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;

public class CourseController implements HttpHandler {

    private final CourseService service = new CourseService();

    @Override
    public void handle(HttpExchange exchange) throws java.io.IOException {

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

        String response="";
        int statusCode = 200;

        try{

            String method = exchange.getRequestMethod();

            if ("GET".equalsIgnoreCase(method)) {
                response = JsonUtil.toJson(service.getCourses());
            } else if ("POST".equalsIgnoreCase(method)) {
                Course c = buildCourseFromForm(readBody(exchange), false);
                service.saveCourse(c);
                response = "{\"success\":true,\"message\":\"Course added successfully\"}";
            } else if ("PUT".equalsIgnoreCase(method)) {
                Course c = buildCourseFromForm(readBody(exchange), true);
                service.saveCourse(c);
                response = "{\"success\":true,\"message\":\"Course updated successfully\"}";
            } else if ("DELETE".equalsIgnoreCase(method)) {
                int id = getIdFromQuery(exchange.getRequestURI().getRawQuery());
                service.deleteCourse(id);
                response = "{\"success\":true,\"message\":\"Course deleted successfully\"}";
            } else {
                statusCode = 405;
                response = "{\"success\":false,\"message\":\"Method not allowed\"}";
            }

        }catch(Exception e){
            statusCode = 500;
            response = "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}";
        }

        try{
            CORSUtil.addCORSHeaders(exchange);
            exchange.sendResponseHeaders(statusCode, response.getBytes().length);

            try (OutputStream os=exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }catch(Exception ex){ /* Handle exception if needed */ }
    }

    private String readBody(HttpExchange exchange) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(exchange.getRequestBody(), java.nio.charset.StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        }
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

    private Course buildCourseFromForm(String body, boolean requireId) {
        String[] pairs = body.split("&");
        Course c = new Course();

        for (String pair : pairs) {
            if (pair.isEmpty()) continue;
            String[] kv = pair.split("=", 2);
            String key = java.net.URLDecoder.decode(kv[0], java.nio.charset.StandardCharsets.UTF_8);
            String value = kv.length > 1 ? java.net.URLDecoder.decode(kv[1], java.nio.charset.StandardCharsets.UTF_8) : "";

            switch (key) {
                case "courseId":
                    if (!value.isEmpty()) {
                        c.setCourseId(Integer.parseInt(value));
                    }
                    break;
                case "courseName":
                    c.setCourseName(value);
                    break;
                case "courseCode":
                    c.setCourseCode(value);
                    break;
                case "credits":
                    if (!value.isEmpty()) {
                        c.setCredits(Integer.parseInt(value));
                    }
                    break;
                case "department":
                    c.setDepartment(value);
                    break;
                default:
                    break;
            }
        }

        if (requireId && c.getCourseId() == 0) {
            throw new IllegalArgumentException("courseId is required");
        }

        return c;
    }
}