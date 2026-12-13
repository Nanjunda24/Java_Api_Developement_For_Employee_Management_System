package com.telusko.emp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id ; 
	
	private String name ;
	
	private Integer age ;
	
	private String mail;
	
	private Long phoneNumber;
	
	private Double salary;
	
	private String address;
	
	public Employee() {	
		
	}

	public Employee(Integer id, String name, Integer age, String mail, Long phoneNumber, Double salary,
			String address) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.mail = mail;
		this.phoneNumber = phoneNumber;
		this.salary = salary;
		this.address = address;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public Long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", mail=" + mail + ", phoneNumber="
				+ phoneNumber + ", salary=" + salary + ", Address=" + address + "]";
	}
	
	
}
