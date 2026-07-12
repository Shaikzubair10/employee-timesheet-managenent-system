package com.zubair.employeetimesheet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.dto.ForgotPasswordRequest;
import com.zubair.employeetimesheet.dto.ResetPasswordRequest;
import com.zubair.employeetimesheet.dto.VerifyOtpRequest;
import com.zubair.employeetimesheet.service.ForgotPasswordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/forgot-password")
public class ForgotPasswordController {

    @Autowired
    private ForgotPasswordService forgotPasswordService;

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(
            @Valid @RequestBody ForgotPasswordRequest request) {

        return ResponseEntity.ok(
                forgotPasswordService.sendOtp(
                        request.getEmail()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @Valid @RequestBody VerifyOtpRequest request) {

        return ResponseEntity.ok(
                forgotPasswordService.verifyOtp(
                        request.getEmail(),
                        request.getOtp()));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request) {

        return ResponseEntity.ok(
                forgotPasswordService.resetPassword(
                        request.getEmail(),
                        request.getNewPassword()));
    }
}