package com.emp.EmployeeMng.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emp.EmployeeMng.Dao.EmpRepository;
import com.emp.EmployeeMng.Entity.Employee;

@Service
public class EmpServicelmpl implements EmpService {
	
	@Autowired
	EmpRepository repository;

	@Override
	public void addData(Employee emp) {
		
		repository.save(emp);
		
	}
	
	@Override
	public List<Employee> getData(){
		
		return repository.findAll();
	}
	
	@Override
	public Employee updateData(Employee emp,Long id) {
		Employee employee = repository.findById(id).orElse(null);
		
		if(employee!=null) {
			
			employee.setId(emp.getId());
			employee.setName(emp.getName());
			employee.setSalary(emp.getSalary());
		}
		
		return repository.save(employee);
	}
	
	@Override
	public String deleteData(Long id) {
		
		repository.deleteById(id);
		
		return "data deleted successfully";
	}

}
