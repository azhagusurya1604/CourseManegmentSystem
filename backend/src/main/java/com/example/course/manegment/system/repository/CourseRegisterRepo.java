package com.example.course.manegment.system.repository;

import com.example.course.manegment.system.modle.CourseRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRegisterRepo extends JpaRepository<CourseRegistration,Integer>{

}
