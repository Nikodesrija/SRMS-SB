package com.srms.controller;

import com.srms.model.Staff;
import com.srms.model.User;
import com.srms.service.StaffService;
import com.srms.repository.UserRepository;
import com.srms.util.CORSUtil;
import com.srms.util.JsonUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

public class StaffController implements HttpHandler {

    private final StaffService staffService = new StaffService();
    private final UserRepository userRepo = new UserRepository();

    @Override
    public void handle(HttpExchange exchange) throws IOException {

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
            URI uri = exchange.getRequestURI();
            String query = uri.getRawQuery();

            if ("GET".equalsIgnoreCase(method)) {
                if (query != null && query.contains("username=")) {
                    String username = getQueryParam(query, "username");
                    User u = userRepo.findByUsername(username);
                    if (u == null) {
                        statusCode = 404;
                        response = "{\"success\":false,\"message\":\"User not found\"}";
                    } else {
                        Staff s = staffService.getByUserId(u.getUserId());
                        if (s == null) {
                            statusCode = 404;
                            response = "{\"success\":false,\"message\":\"Staff profile not found\"}";
                        } else {
                            response = "{\"success\":true,\"data\":" + s.toString() + "}";
                        }
                    }
                } else {
                    List<Staff> list = staffService.getAllStaff();
                    response = JsonUtil.toJson(Collections.unmodifiableList(list));
                }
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

    private String getQueryParam(String query, String name) {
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

