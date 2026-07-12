package com.zubair.employeetimesheet.entity;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "timesheets")
public class Timesheet {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long timesheetId;

@NotNull(message = "Work Date is required")
private LocalDate workDate;

@NotNull(message = "Hours Worked is required")
@DecimalMin(value = "1.0", message = "Minimum 1 hour")
@DecimalMax(value = "24.0", message = "Maximum 24 hours")
private Double hoursWorked;

@NotBlank(message = "Task Description is required")
private String taskDescription;

@Column(nullable = false)
private String status;

private String remarks;

private LocalDate approvedDate;

@ManyToOne
@JoinColumn(name = "employee_id")
private Employee employee;

@ManyToOne
@JoinColumn(name = "task_id")
private Task task;

@ManyToOne
@JoinColumn(name = "approved_by")
private Employee approvedBy;

public Timesheet() {
}

public Long getTimesheetId() {
    return timesheetId;
}

public void setTimesheetId(Long timesheetId) {
    this.timesheetId = timesheetId;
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

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

public String getRemarks() {
    return remarks;
}

public void setRemarks(String remarks) {
    this.remarks = remarks;
}

public LocalDate getApprovedDate() {
    return approvedDate;
}

public void setApprovedDate(LocalDate approvedDate) {
    this.approvedDate = approvedDate;
}

public Employee getEmployee() {
    return employee;
}

public void setEmployee(Employee employee) {
    this.employee = employee;
}

public Task getTask() {
    return task;
}

public void setTask(Task task) {
    this.task = task;
}

public Employee getApprovedBy() {
    return approvedBy;
}

public void setApprovedBy(Employee approvedBy) {
    this.approvedBy = approvedBy;
}


}
