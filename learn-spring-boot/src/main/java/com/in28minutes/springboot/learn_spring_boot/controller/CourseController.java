package com.in28minutes.springboot.learn_spring_boot.controller;
// create /course
//Course id , name , author

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CourseController {


    @GetMapping("/course")
    public List<Course> retrieveAllCourses(){
        return Arrays.asList(
                new Course(1,"Learn AWS","in28minutes"),
                new Course(2,"Learn Devops","in28minutes"),
                new Course(3,"Learn Java","in28minutes"),
                new Course(4,"Learn Azure","in28minutes"),
                new Course(5,"Learn Google Clouds","in28minutes")
        );
    }

}
