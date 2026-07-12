package com.zubair.employeetimesheet.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.PasswordResetOtp;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.repository.PasswordResetOtpRepository;

@Service
public class ForgotPasswordService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordResetOtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String sendOtp(String email) {

        Employee employee =
                employeeRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Email not found"));

        String otp = String.format("%06d",
                new Random().nextInt(1000000));

        PasswordResetOtp passwordResetOtp =
                new PasswordResetOtp();

        passwordResetOtp.setEmail(email);
        passwordResetOtp.setOtp(otp);
        passwordResetOtp.setVerified(false);
        passwordResetOtp.setExpiryTime(
                LocalDateTime.now().plusMinutes(5));

        otpRepository.save(passwordResetOtp);

        emailService.sendEmail(
                employee.getEmail(),
                "Password Reset OTP",
                "Your OTP is: " + otp
                        + "\n\nThis OTP is valid for 5 minutes.");

        return "OTP sent successfully.";
    }

    public String verifyOtp(
            String email,
            String otp) {

        PasswordResetOtp passwordResetOtp =
                otpRepository
                        .findTopByEmailOrderByExpiryTimeDesc(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "OTP not found"));

        if (passwordResetOtp.getExpiryTime()
                .isBefore(LocalDateTime.now())) {

            return "OTP has expired";
        }

        if (!passwordResetOtp.getOtp().equals(otp)) {

            return "Invalid OTP";
        }

        passwordResetOtp.setVerified(true);

        otpRepository.save(passwordResetOtp);

        return "OTP verified successfully";
    }

    public String resetPassword(
            String email,
            String newPassword) {

        PasswordResetOtp passwordResetOtp =
                otpRepository
                        .findTopByEmailOrderByExpiryTimeDesc(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "OTP not found"));

        if (!passwordResetOtp.isVerified()) {

            return "Please verify OTP first";
        }

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        employee.setPassword(
                passwordEncoder.encode(newPassword));

        employeeRepository.save(employee);

        otpRepository.delete(passwordResetOtp);

        return "Password reset successfully";
    }
}