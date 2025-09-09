package com.pksa.student_registraion.service;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	@Autowired
	private JavaMailSender javaMailSender;
	
	
	public void sendOtpToMail(String email, String otp) throws MessagingException {
		try {
			MimeMessage mimeMessage = javaMailSender.createMimeMessage();
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
			mimeMessageHelper.setTo(email);
			mimeMessageHelper.setSubject("Your OTP is:");
			mimeMessageHelper.setText("Your OTP is: " + otp, true);
			javaMailSender.send(mimeMessage);
		} catch (MessagingException e) {
			
			System.err.println("Failed to send email to " + email + ": " + e.getMessage());
			e.printStackTrace();
			throw e;                         
		}
		catch (Exception e) {
          
            System.err.println("Unexpected error sending email to " + email + ": " + e.getMessage());
            e.printStackTrace();
            throw new MessagingException("Unexpected error sending OTP email to " + email, e);
        }
	}

	public String generateOtp() {
		SecureRandom random = new SecureRandom();
		int otp = 100000 + random.nextInt(900000);    //Generates a random number
		return String.valueOf(otp);                  
	}

}
