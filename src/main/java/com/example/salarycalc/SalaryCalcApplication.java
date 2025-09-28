package com.example.salarycalc;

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
	public Function<SalaryRequest, SalaryResponse> processSalary() {
		return request -> {
			double total = request.getBaseSalary() * (1 + request.getBonusPercentage() / 100.0);
			return new SalaryResponse(request.getEmployeeId(), total);
		};
	}
}