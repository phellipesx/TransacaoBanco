package br.com.portfolio.transaction_service.kafka;


import br.com.portfolio.transaction_service.kafka.event.TransactionApprovedEvent;
import br.com.portfolio.transaction_service.kafka.event.TransactionRejectedEvent;
import br.com.portfolio.transaction_service.service.IdempotencyService;
import br.com.portfolio.transaction_service.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionStatusConsumer {

    private final TransactionService service;
    private final IdempotencyService idempotencyService;
    private static final Logger log =
            LoggerFactory.getLogger(TransactionStatusConsumer.class);


    @RetryableTopic(

            attempts = "4",

            backoff = @Backoff(
                    delay = 2000,
                    multiplier = 2
            ),

            dltTopicSuffix = "-dlt"

    )
    @KafkaListener(
            topics = "transaction-approved",
            groupId = "transaction-status-group"
    )
    public void approved(TransactionApprovedEvent event){

        if(idempotencyService.alreadyProcessed(event.transactionId())){
            log.info("Evento já processado.");
            return;
        }

        service.updateStatus(
                event.transactionId(),
                event.status()
        );

        idempotencyService.markAsProcessed(
                event.transactionId()
        );

    }

    @RetryableTopic(
            attempts = "4",
            backoff = @Backoff(
                    delay = 2000,
                    multiplier = 2
            ),
            dltTopicSuffix = "-dlt"
    )
    @KafkaListener(
            topics = "transaction-rejected",
            groupId = "transaction-status-group"
    )
    public void rejected(TransactionRejectedEvent event){

        if(idempotencyService.alreadyProcessed(event.transactionId())){
            log.info("Evento já processado.");
            return;
        }

        service.updateStatus(
                event.transactionId(),
                event.status()
        );

        idempotencyService.markAsProcessed(
                event.transactionId()
        );

    }

}