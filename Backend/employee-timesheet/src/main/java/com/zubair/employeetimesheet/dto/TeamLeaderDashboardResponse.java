package com.zubair.employeetimesheet.dto;

public class TeamLeaderDashboardResponse {

    private long totalTeamMembers;

    private long pendingTimesheets;

    private long totalTasks;

    private long pendingTasks;

    private long completedTasks;

    public TeamLeaderDashboardResponse() {
    }

    public long getTotalTeamMembers() {
        return totalTeamMembers;
    }

    public void setTotalTeamMembers(long totalTeamMembers) {
        this.totalTeamMembers = totalTeamMembers;
    }

    public long getPendingTimesheets() {
        return pendingTimesheets;
    }

    public void setPendingTimesheets(long pendingTimesheets) {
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

    public long getCompletedTasks() {
        return completedTasks;
    }

    public void setCompletedTasks(long completedTasks) {
        this.completedTasks = completedTasks;
    }
}