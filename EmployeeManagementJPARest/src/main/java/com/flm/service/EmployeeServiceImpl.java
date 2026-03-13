package com.flm.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.flm.model.Employee;
import com.flm.repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	EmployeeRepository repo;
	@Override
	public String addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return repo.addEmployee(employee);
	}
	@Override
	public String updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return repo.updateEmployee(employee);
	}
	@Override
	public String deleteEmployee(int employeeId) {
		// TODO Auto-generated method stub
		return repo.deleteEmployee(employeeId);
	}
	@Override
	public Employee getEmployee(int employeeId) {
		// TODO Auto-generated method stub
		return repo.getEmployee(employeeId);
	}
	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return repo.getAllEmployees();
	}
	@Override
	public List<Employee> getAllEmployeesBetween(int intialSal, int finalSal) {
		// TODO Auto-generated method stub
		return repo.getAllEmployeesBetween(intialSal, finalSal);
	}
	@Override
	public List<Employee> getAllEmployeesByDesg(String empDesg) {
		// TODO Auto-generated method stub
		return repo.getAllEmployeesByDesg(empDesg);
	}

}
