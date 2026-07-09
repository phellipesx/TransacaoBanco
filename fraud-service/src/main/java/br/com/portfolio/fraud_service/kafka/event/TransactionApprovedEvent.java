package br.com.portfolio.fraud_service.kafka.event;

import java.util.UUID;

public record TransactionApprovedEvent(

        UUID transactionId,

        String status

) {
}