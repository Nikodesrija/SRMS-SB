package com.srms.service;

import com.srms.model.Enrollment;
import com.srms.repository.EnrollmentRepository;
import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository repo=new EnrollmentRepository();

    public List<Enrollment> getEnrollments() throws Exception{
        return repo.findAll();
    }

    public void saveEnrollment(Enrollment e) throws Exception {
        repo.save(e);
    }

    public void deleteEnrollment(int enrollmentId) throws Exception {
        repo.delete(enrollmentId);
    }
}