package com.zubair.employeetimesheet.dto;

public class DashboardResponse {

    private long totalEmployees;

    private long totalTimesheets;

    private long pendingTimesheets;
    
    private long totalTasks;

    private long pendingTasks;

    private long totalLeaves;

    private long pendingLeaves;

    public DashboardResponse() {
    }

    

    public DashboardResponse(long totalEmployees, long totalTimesheets, long pendingTimesheets, long totalTasks,
			long pendingTasks, long totalLeaves, long pendingLeaves) {
		super();
		this.totalEmployees = totalEmployees;
		this.totalTimesheets = totalTimesheets;
		this.pendingTimesheets = pendingTimesheets;
		this.totalTasks = totalTasks;
		this.pendingTasks = pendingTasks;
		this.totalLeaves = totalLeaves;
		this.pendingLeaves = pendingLeaves;
	}

	public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(
            long totalEmployees) {

        this.totalEmployees = totalEmployees;
    }

    public long getTotalTimesheets() {
        return totalTimesheets;
    }

    public void setTotalTimesheets(
            long totalTimesheets) {

        this.totalTimesheets = totalTimesheets;
    }

    public long getPendingTimesheets() {
        return pendingTimesheets;
    }

    public void setPendingTimesheets(
            long pendingTimesheets) {

        this.pendingTimesheets = pendingTimesheets;
    }
    public long getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(long totalTasks) {
        this.totalTasks = totalTasks;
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

    public long getPendingLeaves() {
        return pendingLeaves;
    }

    public void setPendingLeaves(long pendingLeaves) {
        this.pendingLeaves = pendingLeaves;
    }
}