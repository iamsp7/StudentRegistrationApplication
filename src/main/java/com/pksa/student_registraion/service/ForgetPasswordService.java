package com.pksa.student_registraion.service;

import java.time.Instant;
import java.util.Date;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.pksa.student_registraion.entity.Student;
import com.pksa.student_registraion.exception.EmailNotFoundException;
import com.pksa.student_registraion.exception.InvalidOtpException;
import com.pksa.student_registraion.exception.ChangepasswordException;
import com.pksa.student_registraion.repository.StudentRepository;

@Service
public class ForgetPasswordService {

    @Autowired
    private EmailService emailService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private static final Logger logger = LoggerFactory.getLogger(ForgetPasswordService.class);

    public ResponseEntity<String> verifyEmail(String email, HttpSession session) {
        try {
            Student student = studentRepository.findByStudentEmail(email)
                    .orElseThrow(() -> new EmailNotFoundException("Email Not Found: " + email));

            String otp = emailService.generateOtp();
            emailService.sendOtpToMail(email, otp);

            session.setAttribute("otp", otp);
            session.setAttribute("otpExpirationTime", new Date(System.currentTimeMillis() + 70 * 1000));

            return ResponseEntity.ok("OTP sent for verification");
        } catch (EmailNotFoundException e) {
            logger.error("Email not found: {}", email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (MessagingException e) {
            logger.error("Failed to send OTP email: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to send email");
        } catch (Exception e) {
            logger.error("Unexpected error during email verification: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

    public ResponseEntity<String> verifyOtp(String otp, String email, HttpSession session) {
        try {
            Student student = studentRepository.findByStudentEmail(email)
                    .orElseThrow(() -> new EmailNotFoundException("Email Not Found: " + email));

            String sessionOtp = (String) session.getAttribute("otp");
            Date otpExpirationTime = (Date) session.getAttribute("otpExpirationTime");

            if (sessionOtp == null || !sessionOtp.equals(otp)) {
                throw new InvalidOtpException("Invalid OTP for email " + email);
            }

            if (otpExpirationTime.before(Date.from(Instant.now()))) {
                session.removeAttribute("otp");
                session.removeAttribute("otpExpirationTime");
                throw new InvalidOtpException("OTP has expired for email " + email);
            }

            return ResponseEntity.ok("OTP is verified");
        } catch (InvalidOtpException e) {
            logger.error("Invalid OTP for email {}: {}", email, e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during OTP verification: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

    public ResponseEntity<String> changePassword(String newPassword, String email, String repeatPassword, HttpSession session) {
        try {
            logger.info("Start changing password for: {}", email);

            Student student = studentRepository.findByStudentEmail(email)
                    .orElseThrow(() -> new EmailNotFoundException("Email Not Found: " + email));

            if (!newPassword.equals(repeatPassword)) {
                throw new ChangepasswordException("New password and repeat password do not match");
            }

            String hashedPassword = passwordEncoder.encode(newPassword);
            student.setStudentPassword(hashedPassword);

            studentRepository.save(student);
            logger.info("Password changed successfully for: {}", email);

            return ResponseEntity.ok("Password changed successfully");
        } catch (ChangepasswordException e) {
            logger.error("Change password error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error during password change: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }
}
