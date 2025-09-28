package com.salarycalc;

public class SalaryResponse {
    private double totalSalary;

    public SalaryResponse() {}

    public SalaryResponse(double totalSalary) {
        this.totalSalary = totalSalary;
    }

    public double getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(double totalSalary) {
        this.totalSalary = totalSalary;
    }
}