package com.example.course.manegment.system.service;

import com.example.course.manegment.system.modle.Course;
import com.example.course.manegment.system.modle.CourseRegistration;
import com.example.course.manegment.system.repository.CourseRegisterRepo;
import com.example.course.manegment.system.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServices {

    @Autowired
    CourseRepo CourseRepo;

    @Autowired
    CourseRegisterRepo CourseRegisterRepo;


    public List<Course> availableCourses() {
        return CourseRepo.findAll();  // ✅ correct
    }

    public List<CourseRegistration> detils() {

        return CourseRegisterRepo.findAll();

    }

    public CourseRegistration addDetails(String name, String email, String courseName) {
        CourseRegistration cr = new CourseRegistration(name, email, courseName);
        return CourseRegisterRepo.save(cr);
    }
}
