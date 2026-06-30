package com.emp.EmployeeMng.Controller;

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

import com.emp.EmployeeMng.Entity.Employee;
import com.emp.EmployeeMng.Service.EmpService;

@RestController
@RequestMapping("/employee")
public class EmpController {
	
	@Autowired
	EmpService service;
	
	
	//Add data
	@PostMapping("/add")
	public String addData(@RequestBody Employee emp) {
		
		service.addData(emp);
		return "Data added successfully.!";
		
	}
	
	//get data
	@GetMapping("/get")
	public List<Employee> getData(){
		
		return service.getData();
	}
	
	//update data
	@PutMapping("/update/{id}")
	public Employee updateData(@RequestBody Employee emp , @PathVariable Long id) {
		
		return service.updateData(emp,id);
		
	}
	
	//delete data
	@DeleteMapping("/delete/{id}")
	public String deleteData(@PathVariable Long id ) {
		
		service.deleteData(id);
		return "Data deleted successfully";
		
	}

}
