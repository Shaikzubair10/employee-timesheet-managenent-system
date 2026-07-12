package com.zubair.employeetimesheet.dto;

public class DashboardReportResponse {

    private long totalEmployees;
    private long totalTasks;
    private long pendingTasks;
    private long totalTimesheets;
    private long pendingTimesheets;
    private long approvedTimesheets;
    private long rejectedTimesheets;
    private long totalLeaveRequests;

    public DashboardReportResponse() {
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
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

    public long getTotalTimesheets() {
        return totalTimesheets;
    }

    public void setTotalTimesheets(long totalTimesheets) {
        this.totalTimesheets = totalTimesheets;
    }

    public long getPendingTimesheets() {
        return pendingTimesheets;
    }

    public void setPendingTimesheets(long pendingTimesheets) {
        this.pendingTimesheets = pendingTimesheets;
    }

    public long getApprovedTimesheets() {
        return approvedTimesheets;
    }

    public void setApprovedTimesheets(long approvedTimesheets) {
        this.approvedTimesheets = approvedTimesheets;
    }

    public long getRejectedTimesheets() {
        return rejectedTimesheets;
    }

    public void setRejectedTimesheets(long rejectedTimesheets) {
        this.rejectedTimesheets = rejectedTimesheets;
    }

    public long getTotalLeaveRequests() {
        return totalLeaveRequests;
    }

    public void setTotalLeaveRequests(long totalLeaveRequests) {
        this.totalLeaveRequests = totalLeaveRequests;
    }
}