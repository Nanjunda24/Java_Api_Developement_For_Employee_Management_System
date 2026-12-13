package com.telusko.emp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.telusko.emp.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee,Integer>{
	

}
