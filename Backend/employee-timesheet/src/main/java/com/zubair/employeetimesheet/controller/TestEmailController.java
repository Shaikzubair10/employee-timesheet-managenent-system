package com.zubair.employeetimesheet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.service.EmailService;

@RestController
public class TestEmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test-email")
    public ResponseEntity<String> testEmail() {

        emailService.sendOtpEmail(
                "shaikzubair1210@gmail.com",
                "123456");

        return ResponseEntity.ok(
                "Email Sent Successfully");
    }
}