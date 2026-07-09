package br.com.portfolio.transaction_service.kafka.event;

import java.util.UUID;

public record TransactionApprovedEvent(

        UUID transactionId,

        String status

) {

}
