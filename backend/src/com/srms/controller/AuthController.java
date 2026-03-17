package com.srms.controller;

import com.srms.model.User;
import com.srms.security.JWTUtil;
import com.srms.service.AuthService;
import com.srms.util.CORSUtil;
import com.sun.net.httpserver.*;
import java.io.*;

public class AuthController implements HttpHandler {

    private final AuthService service=new AuthService();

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

        String response="";

        try{

            BufferedReader br=new BufferedReader(
            new InputStreamReader(exchange.getRequestBody())
            );

            String body=br.readLine();

            String[] data=body.split(",");

            User u=service.login(data[0],data[1]);

            if(u!=null){

                String token=JWTUtil.generateToken(u.getUsername());

                response="{\"success\":true,\"token\":\""+token+"\",\"username\":\""+u.getUsername()+"\",\"role\":\""+u.getRole()+"\",\"lastLogin\":\""+u.getLastLogin()+"\"}";
            }
            else{

                response="{\"success\":false,\"message\":\"Invalid credentials\"}";
            }

        }catch(Exception e){

            response="{\"success\":false,\"message\":\""+e.getMessage()+"\"}";
        }

        CORSUtil.addCORSHeaders(exchange);
        exchange.sendResponseHeaders(200, response.getBytes().length);

        try (OutputStream os=exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }
}