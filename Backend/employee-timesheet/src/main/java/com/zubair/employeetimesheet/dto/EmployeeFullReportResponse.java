package com.zubair.employeetimesheet.dto;

public class EmployeeFullReportResponse {
	
	private Long employeeId;

	private String employeeName;

	private Double totalHours;

	private long totalTasks;

	private long completedTasks;

	private long pendingTasks;

	private long totalLeaves;
	
	public EmployeeFullReportResponse() {
	}

	public EmployeeFullReportResponse(Long employeeId, String employeeName, Double totalHours, long totalTasks,
			long completedTasks, long pendingTasks, long totalLeaves) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.totalHours = totalHours;
		this.totalTasks = totalTasks;
		this.completedTasks = completedTasks;
		this.pendingTasks = pendingTasks;
		this.totalLeaves = totalLeaves;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Double getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(Double totalHours) {
		this.totalHours = totalHours;
	}

	public long getTotalTasks() {
		return totalTasks;
	}

	public void setTotalTasks(long totalTasks) {
		this.totalTasks = totalTasks;
	}

	public long getCompletedTasks() {
		return completedTasks;
	}

	public void setCompletedTasks(long completedTasks) {
		this.completedTasks = completedTasks;
	}

	public long getPendingTasks() {
		return pendingTasks;
	}

	public void setPendingTasks(long pendingTasks) {
		this.pendingTasks = pendingTasks;
	}

	public long getTotalLeaves() {
		return totalLeaves;
	}

	public void setTotalLeaves(long totalLeaves) {
		this.totalLeaves = totalLeaves;
	}
	

}
