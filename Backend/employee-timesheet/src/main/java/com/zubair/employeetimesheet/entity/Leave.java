package com.zubair.employeetimesheet.entity;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.persistence.*;

@Entity
@Table(name = "leaves")
public class Leave {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long leaveId;

@NotBlank(message = "Leave Type is required")
@Column(nullable = false)
private String leaveType;

@NotNull(message = "Start Date is required")
private LocalDate startDate;

@NotNull(message = "End Date is required")
private LocalDate endDate;

@NotBlank(message = "Reason is required")
@Column(nullable = false)
private String reason;

@Column(nullable = false)
private String status;

private LocalDate approvedDate;

@ManyToOne
@JoinColumn(name = "employee_id")
private Employee employee;

@ManyToOne
@JoinColumn(name = "approved_by")
private Employee approvedBy;

public Leave() {
}

public Long getLeaveId() {
    return leaveId;
}

public void setLeaveId(Long leaveId) {
    this.leaveId = leaveId;
}

public String getLeaveType() {
    return leaveType;
}

public void setLeaveType(String leaveType) {
    this.leaveType = leaveType;
}

public LocalDate getStartDate() {
    return startDate;
}

public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
}

public LocalDate getEndDate() {
    return endDate;
}

public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
}

public String getReason() {
    return reason;
}

public void setReason(String reason) {
    this.reason = reason;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

public Employee getEmployee() {
    return employee;
}

public void setEmployee(Employee employee) {
    this.employee = employee;
}

public Employee getApprovedBy() {
    return approvedBy;
}

public void setApprovedBy(Employee approvedBy) {
    this.approvedBy = approvedBy;
}

public LocalDate getApprovedDate() {
	return approvedDate;
}

public void setApprovedDate(LocalDate approvedDate) {
	this.approvedDate = approvedDate;
}



}
