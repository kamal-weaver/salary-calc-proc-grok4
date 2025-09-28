package com.weave.template.salarycalc.model;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalaryCalculationRequestEvent {

  private BigDecimal baseSalary;
  private BigDecimal bonusPercentage;
}