package com.example.course.manegment.system.repository;

import com.example.course.manegment.system.modle.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course,String> {



}
