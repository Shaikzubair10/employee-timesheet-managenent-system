package com.zubair.employeetimesheet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.zubair.employeetimesheet.dto.ChangePasswordRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.dto.ProfileResponse;
import com.zubair.employeetimesheet.dto.UpdateProfileRequest;
import com.zubair.employeetimesheet.service.ProfileService;

import jakarta.validation.Valid;

@RestController
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GetMapping("/profile")
    public ResponseEntity<ProfileResponse> getMyProfile() {

        return ResponseEntity.ok(
                profileService.getMyProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<ProfileResponse> updateMyProfile(
            @Valid @RequestBody
            UpdateProfileRequest request) {

        return ResponseEntity.ok(
                profileService.updateMyProfile(
                        request));
    }
    
    @PutMapping("/profile/change-password")
    public ResponseEntity<String> changePassword(
            @Valid @RequestBody
            ChangePasswordRequest request) {

        return ResponseEntity.ok(
                profileService.changePassword(request));
    }
}