package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/employees")
	public List<Employee> getAllEmpolyees(){
		return employeeService.getAllEmpolyees();
	}
	
	@GetMapping("/employees/{id}")
	public Employee getEmpById(@PathVariable long id) {
		return employeeService.getEmpById(id);
	}
	
	@PostMapping("/addEmployee")
	public Employee addEmployee(@RequestBody Employee employee) {
		return employeeService.addEmployee(employee);
	}
	
	
	@PutMapping("/employees/{id}")
	public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee updateEmployee) {
		 Employee employee = employeeService.updateEmployee(id, updateEmployee);
		return employee;
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<String> deletEmployee(@PathVariable Long id) {
		try {
            employeeService.deleteEmplyee(id);
            return ResponseEntity.ok("Employee deleted successfully with id: " + id);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
	}
	
}
