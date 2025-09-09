package com.pksa.student_registraion.dto;

import static com.pksa.student_registraion.constant.StudentConstant.RegularExpressionConstant.EMAIL_REGEX;
import static com.pksa.student_registraion.constant.StudentConstant.ValidationConstant.EMAIL_INVALID_MESSAGE;

import jakarta.validation.constraints.Pattern;

public class OtpVerification {

    private String otp;

    @Pattern(regexp = EMAIL_REGEX, message = EMAIL_INVALID_MESSAGE)
    private String studentEmail;

    
    public OtpVerification(String otp, String studentEmail) {
        this.otp = otp;
        this.studentEmail = studentEmail;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }
}
