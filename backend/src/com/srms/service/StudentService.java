package com.srms.service;

import com.srms.model.Student;
import com.srms.model.User;
import com.srms.repository.StudentRepository;
import com.srms.repository.UserRepository;
import java.util.List;

public class StudentService {

    private StudentRepository repo = new StudentRepository();
    private UserRepository userRepo = new UserRepository();

    public void addStudent(Student s) throws Exception {

        // 1) Create user account for this student
        User u = new User();
        u.setUsername(s.getEmail() != null && !s.getEmail().isEmpty()
                ? s.getEmail()
                : (s.getFirstName() + "." + s.getLastName()).toLowerCase());
        u.setPassword("pass123"); // default password
        u.setRole("student");

        int userId = userRepo.saveAndReturnId(u);

        // 2) Link user to student and save student record
        s.setUserId(userId);
        if (s.getStatus() == null || s.getStatus().isEmpty()) {
            s.setStatus("Active");
        }
        repo.save(s);
    }

    public List<Student> getStudents() throws Exception {

        return repo.findAll();
    }

    public void updateStudent(Student s) throws Exception {
        repo.update(s);
    }

    public void deleteStudent(int id) throws Exception {
        repo.deleteById(id);
    }

    public Student getByUsername(String username) throws Exception {
        User u = userRepo.findByUsername(username);
        if (u == null) {
            return null;
        }
        return repo.findByUserId(u.getUserId());
    }
}