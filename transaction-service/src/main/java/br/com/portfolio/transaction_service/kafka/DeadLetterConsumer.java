package br.com.portfolio.transaction_service.kafka;

import br.com.portfolio.transaction_service.kafka.event.TransactionApprovedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DeadLetterConsumer {

    @KafkaListener(
            topics = "transaction-approved-dlt",
            groupId = "transaction-dlt-group"
    )
    public void approvedDlt(TransactionApprovedEvent event) {

        System.out.println("========= DLQ =========");
        System.out.println(event);
        System.out.println("=======================");

    }

}