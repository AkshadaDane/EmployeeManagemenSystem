package com.emp.EmployeeMng.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.emp.EmployeeMng.Entity.Employee;

public interface EmpRepository extends JpaRepository<Employee,Long> {

	


}
