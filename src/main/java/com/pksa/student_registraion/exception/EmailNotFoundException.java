package com.pksa.student_registraion.exception;

public class EmailNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String Message;

	public EmailNotFoundException(String message) {
		super();
		Message = message;
	}

	public String getMessage() {
		return Message;
	}

	public void setMessage(String message) {
		Message = message;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	

}
