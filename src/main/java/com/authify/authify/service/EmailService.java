package com.authify.authify.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.properties.mail.smtp.from}")
    private String fromEmail;

    public void sendWellcomeEmail (String toEmail, String name){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Wellcome to our platform");
        message.setText("Hello "+name+",\n\nThanks For Registering With Us!\n\nRegards,\nAuthify Team");
        javaMailSender.send(message);
    }
    public void sendResetOtpEmail(String toEmail, String otp){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Password Reset OTP");
        message.setText("Your otp for Resetting your password is "+otp+". use this otp to proceed with resetting your password.");
        javaMailSender.send(message);
    }
    public void sendOtpEmail (String toEmail, String otp){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Verify Otp");
        message.setText("Your Verification Code Is "+otp+" .");
        javaMailSender.send(message);
    }
}
