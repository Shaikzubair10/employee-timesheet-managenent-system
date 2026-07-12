package com.zubair.employeetimesheet.dto;

public class EmployeeDashboardResponse {

    private long myTasks;

    private long pendingTasks;

    private long completedTasks;

    private long myTimesheets;

    private long myLeaves;

    private long pendingLeaves;

    public EmployeeDashboardResponse() {
    }

    public long getMyTasks() {
        return myTasks;
    }

    public void setMyTasks(long myTasks) {
        this.myTasks = myTasks;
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

    public long getMyTimesheets() {
        return myTimesheets;
    }

    public void setMyTimesheets(long myTimesheets) {
        this.myTimesheets = myTimesheets;
    }

    public long getMyLeaves() {
        return myLeaves;
    }

    public void setMyLeaves(long myLeaves) {
        this.myLeaves = myLeaves;
    }

    public long getPendingLeaves() {
        return pendingLeaves;
    }

    public void setPendingLeaves(long pendingLeaves) {
        this.pendingLeaves = pendingLeaves;
    }
}