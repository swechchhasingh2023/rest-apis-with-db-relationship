package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Course;
import com.example.demo.model.Employee;
import com.example.demo.repository.CourseRepo;
import com.example.demo.repository.EmployeeRepo;

@Service
public class CourseService {
	@Autowired
	private CourseRepo courseRepo;
	@Autowired
	private EmployeeRepo employeeRepo;
	
	
	   // Add a new course to an employee
    public Course addCourse(Long employeeId, Course course) {
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));
//        course.setEmployee(employee);
//        return courseRepo.save(course);
        course.setEmployee(employee);
        return courseRepo.save(course);
    }
    
    // Get all courses of an employee
    public List<Course> getCoursesByEmployee(Long employeeId) {
        return courseRepo.findByEmployeeId(employeeId);
    }
    
    
	
//	// Add a new course to an employee
//	public Course addNewCourse(Long id, Course course) {
//		Employee emp = employeeRepo.findById(id)
//				.orElseThrow(() -> new RuntimeException("Employee not found: " + id));
//		
//		  // Keep both sides consistent
//		 emp.addCourse(course);
//		 employeeRepo.save(emp);
//		 return course;
//	}
//	
//    public List<Course> getCoursesByEmployee(Long employeeId) {
//        return courseRepo.findByEmployeeId(employeeId);
//    }
}
