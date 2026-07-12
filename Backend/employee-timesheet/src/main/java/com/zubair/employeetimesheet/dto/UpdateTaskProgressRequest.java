package com.zubair.employeetimesheet.dto;

import jakarta.validation.constraints.NotNull;

public class UpdateTaskProgressRequest {

    @NotNull(message = "Completed Hours is required")
    private Integer completedHours;

    @NotNull(message = "Status is required")
    private String status;

    public UpdateTaskProgressRequest() {
    }

    public Integer getCompletedHours() {
        return completedHours;
    }

    public void setCompletedHours(Integer completedHours) {
        this.completedHours = completedHours;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}