package com.flm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flm.model.Employee;
import com.flm.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	EmployeeService service;
	
	@GetMapping
	public String sayHello() {
		return "Hello This is from EmployeeController";
	}
	@PostMapping("/add")
	public String insertEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}
	@PutMapping("/update")
	public String mergeEmployee(@RequestBody Employee employee) {
		service.updateEmployee(employee);
		return "Employee updated successfully";
	}
	@DeleteMapping("/delete")
	public String deleteEmployee(@PathVariable("eid") int empId) {
		service.deleteEmployee(empId);
		return "Employee deleted successfully";
	}
	@GetMapping("/getEmployee/{eid}")
	public String getEmployee(@PathVariable("eid") int empId) {
		service.getEmployee(empId);
		return "Employee got successfully";
	}
	@GetMapping("/fetchAll")
	public List<Employee> getAll() {
		return service.getAllEmployees();
		
	}
	@GetMapping("/fetchAllBetween/{sal1}/{sal2}")
	public List<Employee> getAllBetween(@PathVariable("sal1") int sal1,@PathVariable("sal2") int sal2) {
		return service.getAllEmployeesBetween(sal1, sal2);
	}
	@GetMapping("/fetchAllByDesg/{desg}")
	public String getAllByDesg(@PathVariable("desg") String desg) {
		service.getAllEmployeesByDesg(desg);
		return "Employee got ByDesg successfully";
	}
	
	
	/*@PostMapping("/fetchAllBetween/{sal1}/{sal2}")
	public List<Employee> getAllEmployeesBetween(@PathVariable("sal1") int sal1, @PathVariable("sal2") int sal2) {
		service.getAllEmployeesBetween(sal1, sal2);
		//service.getAllEmployeesBetween(sal1, sal2);
		return "Employee added successfully";
	}
	*/
	

}
