package com.telusko.emp.service;

import java.util.List;

import com.telusko.emp.model.Employee;

public interface IEmployee  {
	
	public String registerEmployee(Employee employee);
	
	public List<Employee> fetchAllEmployee();
	
	public Employee fetchEmployeeById(Integer id);
	
	public Employee updateEmployeeData(Employee emp);
	
	public String updateEmployeePhoneNumberById(Integer id, Long phoneNumber);
	
	public String deleteEmployeeById(Integer id);
}
