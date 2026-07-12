package com.zubair.employeetimesheet.service;

import org.springframework.beans.factory.annotation.Autowired;
import com.zubair.employeetimesheet.dto.ChangePasswordRequest;
import com.zubair.employeetimesheet.dto.UpdateProfileRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.dto.ProfileResponse;
import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;

@Service
public class ProfileService {

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    public ProfileResponse getMyProfile() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        ProfileResponse response =
                new ProfileResponse();

        response.setEmployeeId(
                employee.getEmployeeId());

        response.setEmployeeName(
                employee.getEmployeeName());

        response.setEmail(
                employee.getEmail());

        response.setPhoneNumber(
                employee.getPhoneNumber());

        response.setDesignation(
                employee.getDesignation());

        response.setShift(
                employee.getShift());

        response.setDepartmentName(
                employee.getDepartment()
                        .getDepartmentName());

        response.setRoleName(
                employee.getRole()
                        .getRoleName());

        return response;
    }
    
    
    public ProfileResponse updateMyProfile(
            UpdateProfileRequest request) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        employee.setPhoneNumber(
                request.getPhoneNumber());

        employee.setDesignation(
                request.getDesignation());

        employee.setShift(
                request.getShift());

        employeeRepository.save(employee);

        ProfileResponse response =
                new ProfileResponse();

        response.setEmployeeId(
                employee.getEmployeeId());

        response.setEmployeeName(
                employee.getEmployeeName());

        response.setEmail(
                employee.getEmail());

        response.setPhoneNumber(
                employee.getPhoneNumber());

        response.setDesignation(
                employee.getDesignation());

        response.setShift(
                employee.getShift());

        response.setDepartmentName(
                employee.getDepartment()
                        .getDepartmentName());

        response.setRoleName(
                employee.getRole()
                        .getRoleName());

        return response;
    }
    
    
    public String changePassword(ChangePasswordRequest request) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        if (!passwordEncoder.matches(
                request.getCurrentPassword(),
                employee.getPassword())) {

            throw new RuntimeException(
                    "Current Password is Incorrect");
        }

        if (!request.getNewPassword()
                .equals(request.getConfirmPassword())) {

            throw new RuntimeException(
                    "New Password and Confirm Password do not match");
        }

        employee.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        employeeRepository.save(employee);

        return "Password Changed Successfully";
    }
    
    
    
}