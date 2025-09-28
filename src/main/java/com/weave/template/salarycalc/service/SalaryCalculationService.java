package com.weave.template.salarycalc.service;

import com.weave.template.salarycalc.model.SalaryCalculationRequestEvent;
import com.weave.template.salarycalc.model.SalaryCalculationResponseEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

public class SalaryCalculationService {

  private static final Logger LOG = LogManager.getLogger(SalaryCalculationService.class);
  private static final BigDecimal PERCENTAGE_DIVISOR = new BigDecimal(100);

  private final StreamBridge streamBridge;

  @Value("${kafka.topics.salary-calculation-response-topic-name}")
  private String salaryCalculationResponseTopicName;

  public SalaryCalculationService(final StreamBridge streamBridge) {

    this.streamBridge = streamBridge;
  }

  @Transactional(propagation = Propagation.REQUIRED, timeoutString = "30")
  public void processSalaryCalculationRequestEvent(
      final SalaryCalculationRequestEvent salaryCalculationRequestEvent) {

    LOG.debug("Entering processSalaryCalculationRequestEvent");

    final BigDecimal bonusAmount = salaryCalculationRequestEvent.getBaseSalary()
        .multiply(salaryCalculationRequestEvent.getBonusPercentage())
        .divide(PERCENTAGE_DIVISOR, 2, RoundingMode.HALF_UP);

    final BigDecimal totalSalary = salaryCalculationRequestEvent.getBaseSalary()
        .add(bonusAmount);

    final SalaryCalculationResponseEvent responseEvent = new SalaryCalculationResponseEvent();
    responseEvent.setBaseSalary(salaryCalculationRequestEvent.getBaseSalary());
    responseEvent.setBonusAmount(bonusAmount);
    responseEvent.setTotalSalary(totalSalary);

    final Message<SalaryCalculationResponseEvent> responseMessage =
        MessageBuilder.withPayload(responseEvent)
            .setHeader(
                "time", ZonedDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_INSTANT))
            .build();

    streamBridge.send(salaryCalculationResponseTopicName, responseMessage);

    LOG.debug("Exiting processSalaryCalculationRequestEvent");
  }
}