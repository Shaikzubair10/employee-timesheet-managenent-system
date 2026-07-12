package com.zubair.employeetimesheet.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.Notification;
import com.zubair.employeetimesheet.repository.NotificationRepository;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public void createNotification(
            Employee employee,
            String message) {

        Notification notification = new Notification();

        notification.setEmployee(employee);

        notification.setMessage(message);

        notification.setCreatedDate(
                LocalDateTime.now());

        notification.setIsRead(false);

        notificationRepository.save(notification);
    }

    public List<Notification> getEmployeeNotifications(
            Long employeeId) {

        return notificationRepository
                .findByEmployeeEmployeeIdOrderByCreatedDateDesc(
                        employeeId);
    }

    public long getUnreadNotificationCount(
            Long employeeId) {

        return notificationRepository
                .countByEmployeeEmployeeIdAndIsRead(
                        employeeId,
                        false);
    }
}