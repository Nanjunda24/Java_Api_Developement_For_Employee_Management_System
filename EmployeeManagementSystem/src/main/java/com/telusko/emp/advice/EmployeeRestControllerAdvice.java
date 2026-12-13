package com.telusko.emp.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.telusko.emp.exception.EmployeeNotFoundException;

@RestControllerAdvice
public class EmployeeRestControllerAdvice {
       
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ErrorDetails> employeeException(EmployeeNotFoundException enf) {
		
		ErrorDetails err = new ErrorDetails(404,enf.getMessage(),LocalDateTime.now());
		
		return new ResponseEntity<ErrorDetails>(err,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> employeeExceptionGenral(Exception e) {
		
		ErrorDetails err = new ErrorDetails(500,e.getMessage(),LocalDateTime.now());
		
		return new ResponseEntity<ErrorDetails>(err,HttpStatus.BAD_REQUEST);
	}
}
