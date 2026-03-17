package com.srms.server;

import com.srms.controller.*;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class ServerApp {

    public static void main(String[] args) throws Exception{

        HttpServer server=HttpServer.create(new InetSocketAddress(8080),0);

        server.createContext("/auth",new AuthController());
        server.createContext("/users", new UserController());
        server.createContext("/students",new StudentController());
        server.createContext("/courses",new CourseController());
        server.createContext("/enrollments",new EnrollmentController());
        server.createContext("/results", new ResultController());
        server.createContext("/staff", new StaffController());

        server.start();

        System.out.println("SRMS running on http://localhost:8080");
    }
}