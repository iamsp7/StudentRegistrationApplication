package com.pksa.student_registraion.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.pksa.student_registraion.dto.ChangePassword;
import com.pksa.student_registraion.dto.OtpVerification;
import com.pksa.student_registraion.exception.ChangepasswordException;
import com.pksa.student_registraion.exception.EmailNotFoundException;
import com.pksa.student_registraion.exception.InvalidOtpException;
import com.pksa.student_registraion.service.ForgetPasswordService;

import jakarta.servlet.http.HttpSession;

@RestController
public class ForgetPasswordController {

    private static final Logger logger = LoggerFactory.getLogger(ForgetPasswordController.class);

    @Autowired
    private ForgetPasswordService forgetPasswordService;

    @PostMapping("/verify-email/{email}")
    public ResponseEntity<String> verifyEmail(@PathVariable String email, HttpSession session) {
        try {
            logger.info("Verifying email: {}", email);
            return forgetPasswordService.verifyEmail(email, session);
        } catch (EmailNotFoundException e) {
            logger.error("Error verifying email: {}", email);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error verifying email: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpVerification otpVerification, HttpSession session) {
        try {
            logger.info("Verifying OTP for email: {}", otpVerification.getStudentEmail());
            return forgetPasswordService.verifyOtp(otpVerification.getOtp(), otpVerification.getStudentEmail(), session);
        } catch (InvalidOtpException e) {
            logger.error("Invalid OTP for email {}: {}", otpVerification.getStudentEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error verifying OTP: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

    @PostMapping("/changePassword")
    public ResponseEntity<String> changePassword(@RequestBody ChangePassword changePassword, HttpSession session) {
        try {
            logger.info("Changing password for: {}", changePassword.getUserEmail());
            return forgetPasswordService.changePassword(
                    changePassword.getCpassword(),
                    changePassword.getUserEmail(),
                    changePassword.getRepeatePassword(),
                    session
            );
        } catch (ChangepasswordException e) {
            logger.error("Error changing password for {}: {}", changePassword.getUserEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error changing password: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

}
