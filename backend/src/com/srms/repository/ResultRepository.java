package com.srms.repository;

import com.srms.config.DBConnection;
import com.srms.model.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultRepository {

    public Result findByEnrollmentId(int enrollmentId) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM results WHERE enrollment_id=?");
        ps.setInt(1, enrollmentId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Result r = new Result();
            r.setResultId(rs.getInt("result_id"));
            r.setEnrollmentId(rs.getInt("enrollment_id"));
            r.setGrade(rs.getString("grade"));
            r.setGradePoints(rs.getDouble("grade_points"));
            r.setCreatedAt(rs.getTimestamp("created_at"));
            return r;
        }
        return null;
    }

    public void upsert(Result r) throws Exception {
        // MySQL upsert using ON DUPLICATE KEY (enrollment_id is UNIQUE)
        String sql = "INSERT INTO results (enrollment_id, grade, grade_points, created_at) VALUES (?,?,?,NOW()) "
                + "ON DUPLICATE KEY UPDATE grade=VALUES(grade), grade_points=VALUES(grade_points)";

        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, r.getEnrollmentId());
        ps.setString(2, r.getGrade());
        // Allow NULL grade_points if no grade
        if (r.getGrade() == null || r.getGrade().isEmpty()) {
            ps.setObject(3, null);
        } else {
            ps.setDouble(3, r.getGradePoints());
        }
        ps.executeUpdate();
    }
}

