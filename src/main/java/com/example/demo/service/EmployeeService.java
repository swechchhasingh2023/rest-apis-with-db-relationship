package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepo;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepo employeeRepo;
	
	public List<Employee> getAllEmpolyees(){
		return employeeRepo.findAll();
	}
	public Employee getEmpById(Long id) {
		return employeeRepo.findById(id)
				 .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
	}
	
	public Employee addEmployee(Employee employee) {
		return employeeRepo.save(employee);
	}
	public Employee updateEmployee(Long id, Employee updatedEmployee) {
		 Employee existingEmployee = employeeRepo.findById(id)
		            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
		 existingEmployee.setName(updatedEmployee.getName());
		    existingEmployee.setDepartment(updatedEmployee.getDepartment());
		    return employeeRepo.save(existingEmployee);
	}
	public void deleteEmplyee(Long id) {
		if(employeeRepo.existsById(id)) {
			employeeRepo.deleteById(id);
		}else {
            throw new RuntimeException("Employee not found with id: " + id);
        }
	}
}
