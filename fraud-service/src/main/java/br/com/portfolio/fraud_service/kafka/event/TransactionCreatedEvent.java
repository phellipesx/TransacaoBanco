package br.com.portfolio.fraud_service.kafka.event;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionCreatedEvent(

        UUID transactionId,

        Long clienteId,

        BigDecimal valor,

        String estabelecimento

) {}
