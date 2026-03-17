package com.srms.service;

import com.srms.model.Course;
import com.srms.repository.CourseRepository;
import java.util.List;

public class CourseService {

    private final CourseRepository repo=new CourseRepository();

    public List<Course> getCourses() throws Exception{
        return repo.findAll();
    }

    public void saveCourse(Course c) throws Exception {
        repo.save(c);
    }

    public void deleteCourse(int courseId) throws Exception {
        repo.delete(courseId);
    }
}