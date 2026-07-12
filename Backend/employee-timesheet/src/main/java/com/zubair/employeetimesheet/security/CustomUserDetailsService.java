package com.zubair.employeetimesheet.security;

import com.zubair.employeetimesheet.entity.Employee;

import com.zubair.employeetimesheet.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public UserDetails loadUserByUsername(
            String email)
            throws UsernameNotFoundException {

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new UsernameNotFoundException(
                                        "User Not Found"));

        return User.builder()
                .username(employee.getEmail())
                .password(employee.getPassword())
                .roles(
                        employee.getRole()
                                .getRoleName())
                .build();
    }
}