package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.User;
import java.sql.*;

public class UserRepository {

    public User findByUsername(String username) throws Exception{

        Connection conn=DBConnection.getConnection();

        PreparedStatement ps=conn.prepareStatement(
        "SELECT * FROM users WHERE username=?"
        );

        ps.setString(1,username);

        ResultSet rs=ps.executeQuery();

        if(rs.next()){

            User u=new User();

            u.setUserId(rs.getInt("user_id"));
            u.setUsername(rs.getString("username"));
            u.setPassword(rs.getString("password"));
            u.setRole(rs.getString("role"));
            u.setCreatedAt(rs.getTimestamp("created_at"));

            return u;
        }

        return null;
    }

    public java.util.List<User> findAll() throws Exception {
        java.util.List<User> list = new java.util.ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM users");

        while (rs.next()) {
            User u = new User();
            u.setUserId(rs.getInt("user_id"));
            u.setUsername(rs.getString("username"));
            u.setPassword(rs.getString("password"));
            u.setRole(rs.getString("role"));
            u.setCreatedAt(rs.getTimestamp("created_at"));
            list.add(u);
        }

        return list;
    }

    public int saveAndReturnId(User u) throws Exception {
        String sql = "INSERT INTO users (username, password, role, created_at) VALUES (?, ?, ?, NOW())";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, u.getUsername());
        ps.setString(2, u.getPassword());
        ps.setString(3, u.getRole());
        ps.executeUpdate();

        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                int id = rs.getInt(1);
                u.setUserId(id);
                return id;
            }
        }
        throw new RuntimeException("Failed to retrieve generated user_id");
    }

    public void update(User u) throws Exception {
        String sql = "UPDATE users SET username=?, role=? WHERE user_id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, u.getUsername());
        ps.setString(2, u.getRole());
        ps.setInt(3, u.getUserId());
        ps.executeUpdate();
    }

    public void updatePassword(int userId, String password) throws Exception {
        String sql = "UPDATE users SET password=? WHERE user_id=?";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, password);
        ps.setInt(2, userId);
        ps.executeUpdate();
    }

    public void deleteById(int userId) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM users WHERE user_id=?");
        ps.setInt(1, userId);
        ps.executeUpdate();
    }
    // Methods related to last_login / status removed to match current schema


}
