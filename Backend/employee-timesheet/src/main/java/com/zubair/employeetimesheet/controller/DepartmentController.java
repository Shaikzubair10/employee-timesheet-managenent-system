package com.zubair.employeetimesheet.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Department;
import com.zubair.employeetimesheet.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // CREATE DEPARTMENT
    @PostMapping
    public ResponseEntity<Department> saveDepartment(
            @Valid @RequestBody Department department) {

        return ResponseEntity.ok(
                departmentService.saveDepartment(department));
    }

    // GET ALL DEPARTMENTS
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {

        return ResponseEntity.ok(
                departmentService.getAllDepartments());
    }
}