package com.weave.template.salarycalc.event;

import com.weave.template.salarycalc.model.SalaryCalculationRequestEvent;
import com.weave.template.salarycalc.service.SalaryCalculationService;

import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class SalaryCalculationRequestEventHandler {

  private static final Logger LOG =
      LogManager.getLogger(SalaryCalculationRequestEventHandler.class);

  private final SalaryCalculationService salaryCalculationService;

  public SalaryCalculationRequestEventHandler(
      final SalaryCalculationService salaryCalculationService) {

    this.salaryCalculationService = salaryCalculationService;
  }

  @Bean
  public Consumer<Message<SalaryCalculationRequestEvent>>
      processSalaryCalculationRequestEvent() {

    return salaryCalculationRequestEventMessage -> {
      LOG.debug("Entering processSalaryCalculationRequestEvent");
      final SalaryCalculationRequestEvent salaryCalculationRequestEvent =
          salaryCalculationRequestEventMessage.getPayload();

      try {

        salaryCalculationService.processSalaryCalculationRequestEvent(
            salaryCalculationRequestEvent);

        LOG.debug("Exiting processSalaryCalculationRequestEvent");

      } catch (final Exception e) {
        LOG.error(() -> "Received unhandled exception during processing:: " + e.getMessage());
        throw new RuntimeException(e);
      }
    };
  }
}