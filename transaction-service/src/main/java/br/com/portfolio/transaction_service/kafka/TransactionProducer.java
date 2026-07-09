package br.com.portfolio.transaction_service.kafka;


import br.com.portfolio.transaction_service.kafka.event.TransactionCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class TransactionProducer {


    private final KafkaTemplate<String, TransactionCreatedEvent> kafkaTemplate;


    private static final String TOPIC = "transaction-created";


    public void send(TransactionCreatedEvent event){

        kafkaTemplate.send(
                TOPIC,
                event.transactionId().toString(),
                event
        );

    }

}