package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate ID
	private long courseId;
	@Column(nullable = false)
	private String courseName;
	private String description;
	
	@ManyToOne(fetch =FetchType.LAZY)
	@JoinColumn(name = "employee_id", nullable = false)
//	@JsonBackReference
	@JsonIgnore
	private Employee employee;
	
	

	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Course(long courseId, String courseName, String description, Employee employee) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.description = description;
		this.employee = employee;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", description=" + description
				+ ", employee=" + employee + "]";
	}
	
	

}
