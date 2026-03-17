package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.Staff;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StaffRepository {

    public List<Staff> findAll() throws Exception {
        List<Staff> list = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM staff");
        while (rs.next()) {
            Staff s = new Staff();
            s.setStaffId(rs.getInt("staff_id"));
            s.setUserId(rs.getInt("user_id"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));
            s.setEmail(rs.getString("email"));
            s.setDepartment(rs.getString("department"));
            list.add(s);
        }
        return list;
    }

    public Staff findByUserId(int userId) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM staff WHERE user_id=?");
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Staff s = new Staff();
            s.setStaffId(rs.getInt("staff_id"));
            s.setUserId(rs.getInt("user_id"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));
            s.setEmail(rs.getString("email"));
            s.setDepartment(rs.getString("department"));
            return s;
        }
        return null;
    }
}

