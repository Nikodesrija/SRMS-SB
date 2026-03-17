package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.Student;
import java.sql.*;
import java.util.*;

public class StudentRepository {

    public List<Student> findAll() throws Exception{

        List<Student> list=new ArrayList<>();

        Connection conn=DBConnection.getConnection();

        Statement st=conn.createStatement();

        ResultSet rs=st.executeQuery("SELECT * FROM students");

        while(rs.next()){

            Student s=new Student();

            s.setStudentId(rs.getInt("student_id"));
            s.setUserId(rs.getInt("user_id"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));
            s.setEmail(rs.getString("email"));
            s.setPhone(rs.getString("phone"));
            s.setDateOfBirth(rs.getDate("date_of_birth"));
            s.setDepartment(rs.getString("department"));
            s.setEnrollmentYear(rs.getInt("enrollment_year"));
            s.setStatus(rs.getString("status"));

            list.add(s);
        }

        return list;
    }

    public void save(Student s) throws Exception{

        String sql="INSERT INTO students(user_id,first_name,last_name,email,phone,date_of_birth,department,enrollment_year,status) VALUES(?,?,?,?,?,?,?,?,?)";

        Connection conn=DBConnection.getConnection();

        PreparedStatement ps=conn.prepareStatement(sql);

        ps.setInt(1, s.getUserId());
        ps.setString(2,s.getFirstName());
        ps.setString(3,s.getLastName());
        ps.setString(4,s.getEmail());
        ps.setString(5,s.getPhone());
        ps.setDate(6,s.getDateOfBirth());
        ps.setString(7,s.getDepartment());
        ps.setInt(8,s.getEnrollmentYear());
        ps.setString(9,s.getStatus());

        ps.executeUpdate();
    }

    public void update(Student s) throws Exception {

        String sql = "UPDATE students SET first_name=?, last_name=?, email=?, phone=?, department=?, enrollment_year=?, status=? WHERE student_id=?";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, s.getFirstName());
        ps.setString(2, s.getLastName());
        ps.setString(3, s.getEmail());
        ps.setString(4, s.getPhone());
        ps.setString(5, s.getDepartment());
        ps.setInt(6, s.getEnrollmentYear());
        ps.setString(7, s.getStatus());
        ps.setInt(8, s.getStudentId());

        ps.executeUpdate();
    }

    public void deleteById(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        // Deleting from users will cascade to students (FK ON DELETE CASCADE)
        PreparedStatement ps = conn.prepareStatement("DELETE FROM users WHERE user_id=(SELECT user_id FROM students WHERE student_id=?)");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public Student findByUserId(int userId) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM students WHERE user_id=?");
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Student s = new Student();
            s.setStudentId(rs.getInt("student_id"));
            s.setUserId(rs.getInt("user_id"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));
            s.setEmail(rs.getString("email"));
            s.setPhone(rs.getString("phone"));
            s.setDateOfBirth(rs.getDate("date_of_birth"));
            s.setDepartment(rs.getString("department"));
            s.setEnrollmentYear(rs.getInt("enrollment_year"));
            s.setStatus(rs.getString("status"));
            return s;
        }
        return null;
    }
}