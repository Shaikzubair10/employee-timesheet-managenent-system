package com.zubair.employeetimesheet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Department;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.DepartmentRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // CREATE
    public Department saveDepartment(
            Department department) {

        return departmentRepository.save(department);
    }

    // GET ALL
    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }

    // GET BY ID
    public Department getDepartmentById(
            Long id) {

        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department Not Found"));
    }

    // UPDATE
    public Department updateDepartment(
            Long id,
            Department department) {

        Department existingDepartment =
                departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department Not Found"));

        existingDepartment.setDepartmentName(
                department.getDepartmentName());

        return departmentRepository.save(
                existingDepartment);
    }

    // DELETE
    public void deleteDepartment(
            Long id) {

        Department department =
                departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department Not Found"));

        departmentRepository.delete(
                department);
    }
}