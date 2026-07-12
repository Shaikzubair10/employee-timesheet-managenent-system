package com.zubair.employeetimesheet.controller;

import java.util.List;



import com.zubair.employeetimesheet.dto.UpdateTaskProgressRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zubair.employeetimesheet.entity.Task;
import com.zubair.employeetimesheet.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> saveTask(
            @Valid @RequestBody Task task) {

        return ResponseEntity.ok(
                taskService.saveTask(task));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {

        return ResponseEntity.ok(
                taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                taskService.getTaskById(id));
    }

    @PutMapping("/{id}/progress")
    public ResponseEntity<Task> updateTaskProgress(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskProgressRequest request) {

        return ResponseEntity.ok(
                taskService.updateTaskProgress(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok(
                "Task Deleted Successfully");
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getTaskCount() {

        return ResponseEntity.ok(
                taskService.getTaskCount());
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Task>> getTasksByEmployee(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                taskService.getTasksByEmployee(employeeId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                taskService.getTasksByStatus(status));
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<Task>> getPendingTasks() {

        return ResponseEntity.ok(
                taskService.getPendingTasks());
    }
}