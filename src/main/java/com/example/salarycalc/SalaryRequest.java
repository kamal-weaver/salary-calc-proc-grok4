package com.example.salarycalc;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SalaryRequest {
    private final String employeeId;
    private final double baseSalary;
    private final double bonusPercentage;

    @JsonCreator
    public SalaryRequest(@JsonProperty("employeeId") String employeeId,
                         @JsonProperty("baseSalary") double baseSalary,
                         @JsonProperty("bonusPercentage") double bonusPercentage) {
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.bonusPercentage = bonusPercentage;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getBonusPercentage() {
        return bonusPercentage;
    }
}