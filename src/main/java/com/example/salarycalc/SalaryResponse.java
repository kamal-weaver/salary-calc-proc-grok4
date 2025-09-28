package com.example.salarycalc;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SalaryResponse {
    private final String employeeId;
    private final double totalSalary;

    @JsonCreator
    public SalaryResponse(@JsonProperty("employeeId") String employeeId,
                          @JsonProperty("totalSalary") double totalSalary) {
        this.employeeId = employeeId;
        this.totalSalary = totalSalary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getTotalSalary() {
        return totalSalary;
    }
}