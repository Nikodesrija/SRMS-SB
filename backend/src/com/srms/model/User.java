package com.srms.model;

import java.sql.Timestamp;

public class User {

    private int userId;
    private String username;
    private String password;
    private String role;
    private boolean status;
    private Timestamp createdAt;
    private Timestamp lastLogin;

    public User(){}

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }

    @Override
    public String toString() {

        return "{"
                + "\"userId\":" + userId
                + ",\"username\":\"" + username + "\""
                + ",\"role\":\"" + role + "\""
                + ",\"status\":" + status
                + ",\"lastLogin\":\"" + lastLogin + "\""
                + "}";
    }
}
