package com.flm.repo;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.flm.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class EmployeeRepositoryImpl implements EmployeeRepository {
	@PersistenceContext
	EntityManager entityManager;
	@Override
	public String addEmployee(Employee employee) {
	// TODO Auto-generated method stub
		entityManager.persist(employee);
		return "Employee Saved Successfully";
	}
	@Override
	public String updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		entityManager.merge(employee);
		return "Employee Updated";
	}
	@Override
	public String deleteEmployee(int employeeId) {
		// TODO Auto-generated method stub
		entityManager.remove(getEmployee(employeeId));
		return "Employee Removed";
	}
	@Override
	public Employee getEmployee(int employeeId) {
		// TODO Auto-generated method stub
		entityManager.find(Employee.class, employeeId);
		return null;
	}
	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e", Employee.class);
		return result.getResultList();
	}
	@Override
	public List<Employee> getAllEmployeesBetween(int intialSal, int finalSal) {
		// TODO Auto-generated method stub
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e where e.empSal between ?1 and ?2" , Employee.class);
		result.setParameter(1, intialSal);
		result.setParameter(2, finalSal);
		return result.getResultList();
	}
	@Override
	public List<Employee> getAllEmployeesByDesg(String empDesg) {
		// TODO Auto-generated method stub
		TypedQuery<Employee> result = entityManager.createQuery("select e from Employee e where e.empDesg = ?1", Employee.class);
		result.setParameter(1, empDesg);
		return result.getResultList() ;
	}

}
