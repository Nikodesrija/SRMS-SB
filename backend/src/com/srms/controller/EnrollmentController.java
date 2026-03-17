package com.srms.controller;

import com.srms.model.Enrollment;
import com.srms.service.EnrollmentService;
import com.srms.util.CORSUtil;
import com.srms.util.JsonUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.OutputStream;

public class EnrollmentController implements HttpHandler {

    private final EnrollmentService service=new EnrollmentService();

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
                response = JsonUtil.toJson(service.getEnrollments());
            } else if ("POST".equalsIgnoreCase(method)) {
                Enrollment e = buildEnrollmentFromForm(readBody(exchange), false);
                service.saveEnrollment(e);
                response = "{\"success\":true,\"message\":\"Enrollment added successfully\"}";
            } else if ("PUT".equalsIgnoreCase(method)) {
                Enrollment e = buildEnrollmentFromForm(readBody(exchange), true);
                service.saveEnrollment(e);
                response = "{\"success\":true,\"message\":\"Enrollment updated successfully\"}";
            } else if ("DELETE".equalsIgnoreCase(method)) {
                int id = getIdFromQuery(exchange.getRequestURI().getRawQuery());
                service.deleteEnrollment(id);
                response = "{\"success\":true,\"message\":\"Enrollment deleted successfully\"}";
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

    private String readBody(HttpExchange exchange) throws java.io.IOException {
        try (java.io.BufferedReader br = new java.io.BufferedReader(
                new java.io.InputStreamReader(exchange.getRequestBody(), java.nio.charset.StandardCharsets.UTF_8))) {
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

    private Enrollment buildEnrollmentFromForm(String body, boolean requireId) {
        String[] pairs = body.split("&");
        Enrollment e = new Enrollment();

        for (String pair : pairs) {
            if (pair.isEmpty()) continue;
            String[] kv = pair.split("=", 2);
            String key = java.net.URLDecoder.decode(kv[0], java.nio.charset.StandardCharsets.UTF_8);
            String value = kv.length > 1 ? java.net.URLDecoder.decode(kv[1], java.nio.charset.StandardCharsets.UTF_8) : "";

            switch (key) {
                case "enrollmentId":
                    if (!value.isEmpty()) {
                        e.setEnrollmentId(Integer.parseInt(value));
                    }
                    break;
                case "studentId":
                    if (!value.isEmpty()) {
                        e.setStudentId(Integer.parseInt(value));
                    }
                    break;
                case "courseId":
                    if (!value.isEmpty()) {
                        e.setCourseId(Integer.parseInt(value));
                    }
                    break;
                case "semester":
                    e.setSemester(value);
                    break;
                default:
                    break;
            }
        }

        if (requireId && e.getEnrollmentId() == 0) {
            throw new IllegalArgumentException("enrollmentId is required");
        }

        return e;
    }
}