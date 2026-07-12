package com.zubair.employeetimesheet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}