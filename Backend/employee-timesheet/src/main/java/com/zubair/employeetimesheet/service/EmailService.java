package com.zubair.employeetimesheet.service;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Random;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setFrom("shaikzubair1210@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Employee Timesheet OTP");

        message.setText(
                "Your OTP is : " + otp);

        mailSender.send(message);
    }
    public String generateOtp() {

        Random random = new Random();

        int otp =
                100000 + random.nextInt(900000);

        return String.valueOf(otp);
    }
    
    public void sendEmail(
            String toEmail,
            String subject,
            String body) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setFrom("shaikzubair1210@gmail.com");
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}