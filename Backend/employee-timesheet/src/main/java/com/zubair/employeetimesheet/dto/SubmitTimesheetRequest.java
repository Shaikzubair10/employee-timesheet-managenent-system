package com.zubair.employeetimesheet.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SubmitTimesheetRequest {

    @NotNull(message = "Work Date is required")
    private LocalDate workDate;

    @NotNull(message = "Hours Worked is required")
    @DecimalMin(value = "1.0", message = "Minimum 1 hour")
    @DecimalMax(value = "24.0", message = "Maximum 24 hours")
    private Double hoursWorked;

    @NotBlank(message = "Task Description is required")
    private String taskDescription;

    @NotNull(message = "Task Id is required")
    private Long taskId;

    public SubmitTimesheetRequest() {
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public Double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(Double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
}