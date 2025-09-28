package com.salarycalc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Function;

@SpringBootApplication
public class SalaryCalcApplication {

    public static void main(String[] args) {
        SpringApplication.run(SalaryCalcApplication.class, args);
    }

    @Bean
    public Function<SalaryRequest, SalaryResponse> salaryProcessor() {
        return request -> {
            double total = request.getBaseSalary() + request.getBonus();
            return new SalaryResponse(total);
        };
    }
}