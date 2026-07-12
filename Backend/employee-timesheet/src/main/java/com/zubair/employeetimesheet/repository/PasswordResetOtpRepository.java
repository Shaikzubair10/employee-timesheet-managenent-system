package com.zubair.employeetimesheet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.PasswordResetOtp;

public interface PasswordResetOtpRepository
        extends JpaRepository<PasswordResetOtp, Long> {

    Optional<PasswordResetOtp> findTopByEmailOrderByIdDesc(
            String email);

    Optional<PasswordResetOtp> findByEmailAndOtp(
            String email,
            String otp);
    
    Optional<PasswordResetOtp> findTopByEmailOrderByExpiryTimeDesc(
            String email);
}