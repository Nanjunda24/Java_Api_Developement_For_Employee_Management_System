package com.telusko.emp.advice;

import java.time.LocalDateTime;

public class ErrorDetails {
     
	private Integer statusCode;
	
	private String msg ;
	
	private LocalDateTime date;
	
	public ErrorDetails() {
		
	}

	public ErrorDetails(Integer statusCode, String msg, LocalDateTime date) {
		super();
		this.statusCode = statusCode;
		this.msg = msg;
		this.date = date;
	}

	public Integer getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(Integer statusCode) {
		this.statusCode = statusCode;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	@Override
	public String toString() {
		return "ErrorDetails [statusCode=" + statusCode + ", msg=" + msg + ", date=" + date + "]";
	}
	
	
}
