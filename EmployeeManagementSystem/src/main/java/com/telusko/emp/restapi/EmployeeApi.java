package com.telusko.emp.restapi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.emp.model.Employee;
import com.telusko.emp.service.EmployeeService;

@RestController
@RequestMapping("/EmployeeManagementSystem")
public class EmployeeApi {
	
	@Autowired
	private EmployeeService service;
	
	
	@PostMapping("/register-employee")
	public ResponseEntity<String> registerEmp(@RequestBody Employee emp)
	{
		String str = service.registerEmployee(emp);
		
		return new ResponseEntity<String>(str,HttpStatus.CREATED);
	}
	
	@GetMapping("/get-all-employee")
	public ResponseEntity<List> getAllEmployee(){
		
		List<Employee> ls = service.fetchAllEmployee();
		
		return new ResponseEntity<List>(ls,HttpStatus.OK);
	}
	
	@GetMapping("/get-employeeById")
	public ResponseEntity<Employee> getEmployeById(@RequestParam("id") Integer id){
		
		Employee emp = service.fetchEmployeeById(id);
		
		return new ResponseEntity<Employee>(emp,HttpStatus.OK);
	}
	
	@PutMapping("update-employee")
	public ResponseEntity<Employee> updateEmployeeData(@RequestBody Employee emp){
		
		Employee e = service.updateEmployeeData(emp);
		
		return new ResponseEntity<Employee>(e, HttpStatus.OK);
	}
     
	@PatchMapping("/update-phone-number/{id}/{mobile}")
	public ResponseEntity<String> modifyEmployeePhoneNumberById(@PathVariable("id")Integer id, @PathVariable("mobile") Long phoneNumber) {
		 String msg =  service.updateEmployeePhoneNumberById(id, phoneNumber);
		 
		 return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete-emplyee")
	public ResponseEntity<String> deleteEmployee(@RequestParam("id") Integer id){
		
		String msg = service.deleteEmployeeById(id);
		
		return new ResponseEntity<String>(msg , HttpStatus.OK);
	}
	
	
	
	
	

}
