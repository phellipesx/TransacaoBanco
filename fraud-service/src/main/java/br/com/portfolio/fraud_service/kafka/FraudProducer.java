package br.com.portfolio.fraud_service.kafka;


import br.com.portfolio.fraud_service.kafka.event.*;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class FraudProducer {


    private final KafkaTemplate<String, Object> kafkaTemplate;


    public void approved(TransactionApprovedEvent event){

        kafkaTemplate.send(
                "transaction-approved",
                event.transactionId().toString(),
                event
        );

    }


    public void rejected(TransactionRejectedEvent event){

        kafkaTemplate.send(
                "transaction-rejected",
                event.transactionId().toString(),
                event
        );

    }

}