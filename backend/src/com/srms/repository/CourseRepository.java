package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.Course;
import java.sql.*;
import java.util.*;

public class CourseRepository {

    public List<Course> findAll() throws Exception{

        List<Course> list=new ArrayList<>();

        try (Connection conn=DBConnection.getConnection();
             Statement st=conn.createStatement();
             ResultSet rs=st.executeQuery(
                     "SELECT c.*, s.staff_id, s.first_name, s.last_name "
                             + "FROM courses c "
                             + "LEFT JOIN staff s ON c.staff_id = s.staff_id")) {

            while(rs.next()){

                Course c=new Course();

                c.setCourseId(rs.getInt("course_id"));
                c.setCourseName(rs.getString("course_name"));
                c.setCourseCode(rs.getString("course_code"));
                c.setCredits(rs.getInt("credits"));
                c.setDepartment(rs.getString("department"));
                c.setCreatedAt(rs.getTimestamp("created_at"));
                int staffId = rs.getInt("staff_id");
                if (!rs.wasNull()) {
                    c.setStaffId(staffId);
                    String fn = rs.getString("first_name");
                    String ln = rs.getString("last_name");
                    String fullName = ((fn != null ? fn : "") + " " + (ln != null ? ln : "")).trim();
                    c.setInstructorName(fullName.isEmpty() ? null : fullName);
                }

                list.add(c);
            }
        }

        return list;
    }

    public void save(Course course) throws Exception {
        String sql;
        boolean update = course.getCourseId() > 0;

        if (update) {
            sql = "UPDATE courses SET course_name=?, course_code=?, credits=?, department=? WHERE course_id=?";
        } else {
            sql = "INSERT INTO courses (course_name, course_code, credits, department, created_at) VALUES (?, ?, ?, ?, NOW())";
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseCode());
            ps.setInt(3, course.getCredits());
            ps.setString(4, course.getDepartment());

            if (update) {
                ps.setInt(5, course.getCourseId());
            }

            ps.executeUpdate();
        }
    }

    public void delete(int courseId) throws Exception {
        String sql = "DELETE FROM courses WHERE course_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ps.executeUpdate();
        }
    }
}