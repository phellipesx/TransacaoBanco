package br.com.portfolio.fraud_service.kafka.event;

import java.util.UUID;

public record TransactionRejectedEvent(

        UUID transactionId,

        String status

) {
}
