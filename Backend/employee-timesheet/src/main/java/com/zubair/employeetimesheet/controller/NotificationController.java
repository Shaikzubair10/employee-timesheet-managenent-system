package com.zubair.employeetimesheet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.Notification;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.service.NotificationService;

@RestController
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getMyNotifications() {

        String email =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        return ResponseEntity.ok(
                notificationService.getEmployeeNotifications(
                        employee.getEmployeeId()));
    }

    @GetMapping("/notifications/unread-count")
    public ResponseEntity<Long> getUnreadCount() {

        String email =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        Employee employee =
                employeeRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        return ResponseEntity.ok(
                notificationService.getUnreadNotificationCount(
                        employee.getEmployeeId()));
    }
}