package com.example.course.manegment.system.controller;


import com.example.course.manegment.system.modle.Course;
import com.example.course.manegment.system.modle.CourseRegistration;
import com.example.course.manegment.system.repository.CourseRegisterRepo;
import com.example.course.manegment.system.service.CourseServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseServices CourseServices;


    @GetMapping("/course")

    public List<Course> availableCourses(){
       return CourseServices.availableCourses();
    }

    @GetMapping("/course/detils")
    public List<CourseRegistration> detils(){
        return CourseServices.detils();
    }

    
    @PostMapping("/course/detils")
    public String addDetils(@RequestParam("name") String name,
                            @RequestParam("email")String email,
                            @RequestParam("courseName")String courseName){
        CourseServices.addDetails(name,email,courseName);
        return "congratulation!"+name+"Course Registered successfully";
    }
}
