package com.zubair.employeetimesheet.dto;

public class ManagerDashboardResponse {

    private long totalTeamLeaders;
    private long totalEmployees;
    private long pendingTimesheets;
    private long pendingLeaves;
    private long totalTasks;

    public ManagerDashboardResponse() {
    }

    public long getTotalTeamLeaders() {
        return totalTeamLeaders;
    }

    public void setTotalTeamLeaders(long totalTeamLeaders) {
        this.totalTeamLeaders = totalTeamLeaders;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public long getPendingTimesheets() {
        return pendingTimesheets;
    }

    public void setPendingTimesheets(long pendingTimesheets) {
        this.pendingTimesheets = pendingTimesheets;
    }

    public long getPendingLeaves() {
        return pendingLeaves;
    }

    public void setPendingLeaves(long pendingLeaves) {
        this.pendingLeaves = pendingLeaves;
    }

    public long getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(long totalTasks) {
        this.totalTasks = totalTasks;
    }
}