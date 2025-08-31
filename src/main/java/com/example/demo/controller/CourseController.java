package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;

@RestController
public class CourseController {
	  @Autowired
	    private CourseService courseService;

	    // Add a course for an employee
	    @PostMapping("/{employeeId}/courses")
	    public Course addCourse(@PathVariable Long employeeId, @RequestBody Course course) {
	        return courseService.addCourse(employeeId, course);
	    }

	    // Get all courses of an employee
	    @GetMapping("/{employeeId}/courses")
	    public List<Course> getCoursesByEmployee(@PathVariable Long employeeId) {
	        return courseService.getCoursesByEmployee(employeeId);
	    }
}
