package com.srms.controller;

import com.srms.model.Result;
import com.srms.service.ResultService;
import com.srms.util.CORSUtil;
import com.srms.util.GradeUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class ResultController implements HttpHandler {

    private final ResultService service = new ResultService();

    @Override
    public void handle(HttpExchange exchange) throws java.io.IOException {

        try {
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

        try {
            String method = exchange.getRequestMethod();

            if ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method)) {
                String body = readBody(exchange);
                Result r = buildResultFromForm(body);
                service.saveOrUpdateResult(r);
                response = "{\"success\":true,\"message\":\"Result saved\"}";
            } else {
                statusCode = 405;
                response = "{\"success\":false,\"message\":\"Method not allowed\"}";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}";
        }

        CORSUtil.addCORSHeaders(exchange);
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }

    private String readBody(HttpExchange exchange) throws java.io.IOException {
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

    private Result buildResultFromForm(String body) {
        String[] pairs = body.split("&");
        Result r = new Result();

        for (String pair : pairs) {
            if (pair.isEmpty()) continue;
            String[] kv = pair.split("=", 2);
            String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String value = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";

            switch (key) {
                case "enrollmentId":
                    if (!value.isEmpty()) r.setEnrollmentId(Integer.parseInt(value));
                    break;
                case "grade":
                    r.setGrade(value);
                    break;
                default:
                    break;
            }
        }

        if (r.getEnrollmentId() == 0) {
            throw new IllegalArgumentException("enrollmentId is required");
        }

        Double points = GradeUtil.gradeToPoints(r.getGrade());
        r.setGradePoints(points != null ? points : 0.0);
        return r;
    }
}

