package com.srms.util;

import com.sun.net.httpserver.HttpExchange;

public class CORSUtil {

    public static void addCORSHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization");
        exchange.getResponseHeaders().add("Access-Control-Max-Age", "3600");
        exchange.getResponseHeaders().add("Content-Type", "application/json");
    }

    public static boolean handleCORSPreflight(HttpExchange exchange) throws Exception {
        String method = exchange.getRequestMethod();

        if ("OPTIONS".equalsIgnoreCase(method)) {
            addCORSHeaders(exchange);
            exchange.sendResponseHeaders(200, -1);
            return true;
        }
        return false;
    }
}
