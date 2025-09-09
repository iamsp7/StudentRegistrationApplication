package com.pksa.student_registraion.constant;

public class StudentConstant {
	private StudentConstant() {}

	 public static class ValidationConstant{
		private ValidationConstant() {}
		
		public static final String EMAIL_INVALID_MESSAGE = "Invalid email format";
	    public static final String PASSWORD_LENGTH_MESSAGE = "Password must be at least 8 characters long";
	    public static final String PASSWORD_COMPLEXITY_MESSAGE = "Password must contain at least one digit, one lowercase letter, and one uppercase letter";
	   
		 
	 }
	 public static class ErrorMessageConstant{
		 
		 private ErrorMessageConstant() {}
	 
	    public static final String EMPLOYEE_CREATED_SUCCESS = "Employee created successfully";
	     public static final String ERROR_EMPLOYEE_NOT_FOUND="Employee not found with ID";

}
	 
	 public static class RegularExpressionConstant{
	 
	 private RegularExpressionConstant() {}
	 
	 public static final String EMAIL_REGEX = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
	    public static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).*$";

	 
	 }

}
