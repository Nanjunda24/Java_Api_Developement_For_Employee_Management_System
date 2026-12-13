package com.telusko.emp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.emp.exception.EmployeeNotFoundException;
import com.telusko.emp.model.Employee;
import com.telusko.emp.repo.EmployeeRepo;

@Service
public class EmployeeService implements IEmployee {
	
	@Autowired	
	private EmployeeRepo repo;

	@Override
	public String registerEmployee(Employee employee) {
		
         repo.save(employee);  
		
		return "Employee register successfull!!! with the id : "+employee.getId();
	}

	@Override
	public List<Employee> fetchAllEmployee() {
	    try {
		List<Employee> ls = repo.findAll();
		return ls;
	    }
	    catch(EmployeeNotFoundException e){
	    	throw new EmployeeNotFoundException("Employee is not found!!!");
	    }
	}

	@Override
	public Employee fetchEmployeeById(Integer id) {
		
		Optional<Employee> emp = repo.findById(id);
		
		if(emp.isPresent())
		{
			Employee emp3 =  emp.get();
			
			return emp3;
		}
		else {
	    	throw new EmployeeNotFoundException("Employee is not found!!!");
		}
		
		
		
		
	}

	@Override
	public Employee updateEmployeeData(Employee emp) {
	    
		Optional<Employee> em = repo.findById(emp.getId());
		
		if(em.isPresent())
		{
			return repo.save(emp);
		}
		else {
			throw new EmployeeNotFoundException("Employee is not found!!!");
		}
	}

	@Override
	public String updateEmployeePhoneNumberById(Integer id, Long phoneNumber) {
		  Optional<Employee> emp = repo.findById(id);
		  
		  if(emp.isPresent()) {
			  
			     Employee e = emp.get();
			     
			     e.setPhoneNumber(phoneNumber);
			     
			     repo.save(e);
			     
			     return "Employee phone number updated successful!! new number is: "+phoneNumber;
		  }
		  else {
			  throw new EmployeeNotFoundException("Employee is not found!!!");
			}
	}

	@Override
	public String deleteEmployeeById(Integer id) {
		     
		Optional<Employee> emp = repo.findById(id);
		if(emp.isPresent())
		{
			repo.deleteById(id);
		return "Employee deleted successfull with the id : "+id;
		}
		else {
			throw new EmployeeNotFoundException("Employee is not found!!!");
		}
	}

}
