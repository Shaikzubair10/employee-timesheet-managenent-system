package com.zubair.employeetimesheet.dto;

public class LoginResponse {

    private String token;

    private String role;

    private String employeeName;
    
    private Long employeeId;

    public LoginResponse() {
    }

    public LoginResponse(
            String token,
            String role,
            String employeeName,
            Long employeeId) {

        this.token = token;
        this.role = role;
        this.employeeName = employeeName;
        this.employeeId = employeeId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(
            String employeeName) {
        this.employeeName = employeeName;
    }
    
    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}