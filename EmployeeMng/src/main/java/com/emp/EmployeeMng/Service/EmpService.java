package com.emp.EmployeeMng.Service;


import java.util.List;

import com.emp.EmployeeMng.Entity.Employee;

public interface EmpService {

	void addData(Employee emp);

	List<Employee> getData();

	Employee updateData(Employee emp, Long id);

	String deleteData(Long id);

	

}
