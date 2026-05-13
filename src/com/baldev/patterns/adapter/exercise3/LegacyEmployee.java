package com.baldev.patterns.adapter.exercise3;

// old system
public class LegacyEmployee {
    private String empCode;
    private String fullName;

    public LegacyEmployee(String empCode, String fullName) {
        this.empCode = empCode;
        this.fullName = fullName;
    }

    public String getEmpCode() {
        return empCode;
    }

    public String getFullName() {
        return fullName;
    }
}