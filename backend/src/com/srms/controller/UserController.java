package com.srms.controller;

import com.srms.model.User;
import com.srms.service.UserService;
import com.srms.util.CORSUtil;
import com.srms.util.JsonUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class UserController implements HttpHandler {

    private final UserService service = new UserService();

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
            if ("GET".equalsIgnoreCase(method)) {
                response = JsonUtil.toJson(service.getUsers());
            } else if ("POST".equalsIgnoreCase(method)) {
                User u = buildUserFromForm(readBody(exchange), false);
                service.addUser(u);
                response = "{\"success\":true,\"message\":\"User added successfully\"}";
            } else if ("PUT".equalsIgnoreCase(method)) {
                User u = buildUserFromForm(readBody(exchange), true);
                if (u.getPassword() != null && !u.getPassword().isEmpty()) {
                    service.resetPassword(u.getUserId(), u.getPassword());
                }
                service.updateUser(u);
                response = "{\"success\":true,\"message\":\"User updated successfully\"}";
            } else if ("DELETE".equalsIgnoreCase(method)) {
                URI uri = exchange.getRequestURI();
                String query = uri.getRawQuery();
                int id = getIdFromQuery(query);
                service.deleteUser(id);
                response = "{\"success\":true,\"message\":\"User deleted successfully\"}";
            } else {
                statusCode = 405;
                response = "{\"success\":false,\"message\":\"Method not allowed\"}";
            }
        } catch (Exception e) {
            statusCode = 500;
            response = "{\"success\":false,\"message\":\"" + e.getMessage() + "\"}";
        }

        try {
            CORSUtil.addCORSHeaders(exchange);
            exchange.sendResponseHeaders(statusCode, response.getBytes().length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        } catch (Exception ex) {
            // ignore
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

    private User buildUserFromForm(String body, boolean requireId) {
        String[] pairs = body.split("&");
        User u = new User();

        for (String pair : pairs) {
            if (pair.isEmpty()) continue;
            String[] kv = pair.split("=", 2);
            String key = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String value = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";

            switch (key) {
                case "userId":
                    if (!value.isEmpty()) {
                        u.setUserId(Integer.parseInt(value));
                    }
                    break;
                case "username":
                    u.setUsername(value);
                    break;
                case "password":
                    u.setPassword(value);
                    break;
                case "role":
                    u.setRole(value);
                    break;
                case "status":
                u.setStatus("true".equals(value) || "1".equals(value));
                    break;
                case "lastLogin":
                    // Handle lastLogin if needed
                    break;  

                default:
                    break;
            }
        }

        if (requireId && u.getUserId() == 0) {
            throw new IllegalArgumentException("userId is required for this operation");
        }

        return u;
    }
}
