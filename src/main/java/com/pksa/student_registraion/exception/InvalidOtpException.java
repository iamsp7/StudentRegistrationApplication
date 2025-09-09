package com.pksa.student_registraion.exception;

public class InvalidOtpException extends RuntimeException {
	
	private String Message;

	public InvalidOtpException(String message) {
		super();
		Message = message;
	}

	public String getMessage() {
		return Message;
	}

	

	public void setMessage(String message) {
		Message = message;
	}
}
