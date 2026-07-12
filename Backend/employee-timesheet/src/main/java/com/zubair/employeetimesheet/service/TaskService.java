package com.zubair.employeetimesheet.service;

import java.util.List;
import com.zubair.employeetimesheet.dto.UpdateTaskProgressRequest;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Task;
import com.zubair.employeetimesheet.repository.TaskRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private EmailService emailService;

    public Task saveTask(Task task) {

        Task savedTask =
                taskRepository.save(task);

        Employee employee =
                employeeRepository
                        .findById(
                                task.getAssignedTo()
                                        .getEmployeeId())
                        .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found"));

        emailService.sendEmail(
                employee.getEmail(),
                "New Task Assigned",
                "Task Name: " + savedTask.getTaskName()
                + "\nDescription: " + savedTask.getDescription()
                + "\nStart Date: " + savedTask.getStartDate()
                + "\nEnd Date: " + savedTask.getEndDate());

        return savedTask;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
        		.orElseThrow(() ->
                new ResourceNotFoundException(
                        "Task Not Found"));
    }

    public Task updateTask(Long id, Task task) {

        Task existingTask =
                taskRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Task Not Found"));

        existingTask.setTaskName(task.getTaskName());
        existingTask.setDescription(task.getDescription());
        existingTask.setStartDate(task.getStartDate());
        existingTask.setEndDate(task.getEndDate());
        existingTask.setStatus(task.getStatus());
        existingTask.setAssignedBy(task.getAssignedBy());
        existingTask.setAssignedTo(task.getAssignedTo());

        return taskRepository.save(existingTask);
    }

    public void deleteTask(Long id) {

        Task task =
                taskRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Task Not Found"));

        taskRepository.delete(task);
    }
    public long getTaskCount() {
        return taskRepository.count();
    }
    
    public List<Task> getTasksByEmployee(
            Long employeeId) {

        return taskRepository
                .findByAssignedToEmployeeId(employeeId);
    }
    
    public List<Task> getTasksByStatus(
            String status) {

        return taskRepository
                .findByStatus(status);
    }
    
    public Task updateTaskProgress(
            Long id,
            UpdateTaskProgressRequest request) {

        Task existingTask =
                taskRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Task Not Found"));

        existingTask.setCompletedHours(
                request.getCompletedHours());

        existingTask.setStatus(
                request.getStatus());

        return taskRepository.save(existingTask);
    }
    
    public long getPendingTaskCount() {

        return taskRepository.countByStatus(
                "ASSIGNED");
    }
    
   
    public long getTaskCountByEmployee(
            Long employeeId) {

        return taskRepository
                .countByAssignedToEmployeeId(
                        employeeId);
    }
    
    
    public long getPendingTaskCountByEmployee(
            Long employeeId) {

        return taskRepository
                .countByAssignedToEmployeeIdAndStatusIn(
                        employeeId,
                        java.util.Arrays.asList(
                                "ASSIGNED",
                                "IN_PROGRESS"));
    }
    
    public long getCompletedTaskCountByEmployee(
            Long employeeId) {

        return taskRepository
                .countByAssignedToEmployeeIdAndStatus(
                        employeeId,
                        "COMPLETED");
    }
    
    public long getTaskCountByEmployees(
            List<Long> employeeIds) {

        return taskRepository
                .countByAssignedToEmployeeIdIn(
                        employeeIds);
    }

    public long getPendingTaskCountByEmployees(
            List<Long> employeeIds) {

        return taskRepository
                .countByAssignedToEmployeeIdInAndStatusIn(
                        employeeIds,
                        java.util.Arrays.asList(
                                "ASSIGNED",
                                "IN_PROGRESS"));
    }

    public long getCompletedTaskCountByEmployees(
            List<Long> employeeIds) {
        return taskRepository
                .countByAssignedToEmployeeIdInAndStatus(
                        employeeIds,
                        "COMPLETED");
    }
    
    public List<Task> getPendingTasks() {

        return taskRepository.findByStatusIn(
                java.util.Arrays.asList(
                        "ASSIGNED",
                        "IN_PROGRESS"));
    }
    
    
    
}