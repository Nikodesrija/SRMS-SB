package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.Enrollment;
import java.sql.*;
import java.util.*;

public class EnrollmentRepository {

    public List<Enrollment> findAll() throws Exception{

        List<Enrollment> list=new ArrayList<>();

        try (Connection conn=DBConnection.getConnection();
             Statement st=conn.createStatement();
             ResultSet rs=st.executeQuery(
                     "SELECT e.enrollment_id, e.student_id, e.course_id, e.semester, e.created_at, r.grade "
                             + "FROM enrollments e "
                             + "LEFT JOIN results r ON e.enrollment_id = r.enrollment_id"
             )) {

            while(rs.next()){

                Enrollment e=new Enrollment();

                e.setEnrollmentId(rs.getInt("enrollment_id"));
                e.setStudentId(rs.getInt("student_id"));
                e.setCourseId(rs.getInt("course_id"));
                e.setSemester(rs.getString("semester"));
                e.setGrade(rs.getString("grade"));
                e.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(e);
            }
        }

        return list;
    }

    public void save(Enrollment e) throws Exception {
        String sql;
        boolean update = e.getEnrollmentId() > 0;

        if (update) {
            sql = "UPDATE enrollments SET student_id=?, course_id=?, semester=? WHERE enrollment_id=?";
        } else {
            sql = "INSERT INTO enrollments (student_id, course_id, semester, created_at) VALUES (?, ?, ?, NOW())";
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setString(3, e.getSemester());

            if (update) {
                ps.setInt(4, e.getEnrollmentId());
            }

            ps.executeUpdate();
        }
    }

    public void delete(int enrollmentId) throws Exception {
        String sql = "DELETE FROM enrollments WHERE enrollment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enrollmentId);
            ps.executeUpdate();
        }
    }
}