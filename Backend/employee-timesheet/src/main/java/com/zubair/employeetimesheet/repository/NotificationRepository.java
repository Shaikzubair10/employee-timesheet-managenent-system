package com.zubair.employeetimesheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByEmployeeEmployeeIdOrderByCreatedDateDesc(
            Long employeeId);

    long countByEmployeeEmployeeIdAndIsRead(
            Long employeeId,
            Boolean isRead);
}