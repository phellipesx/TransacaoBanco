package br.com.portfolio.fraud_service.kafka;

import br.com.portfolio.fraud_service.kafka.event.TransactionApprovedEvent;
import br.com.portfolio.fraud_service.kafka.event.TransactionCreatedEvent;
import br.com.portfolio.fraud_service.kafka.event.TransactionRejectedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
public class FraudConsumer {


    private final FraudProducer producer;


    public FraudConsumer(FraudProducer producer) {
        this.producer = producer;
    }


    @KafkaListener(
            topics = "transaction-created",
            groupId = "fraud-group"
    )
    public void consume(TransactionCreatedEvent event){


        System.out.println("Analisando transação:");
        System.out.println(event);


        if(event.valor().doubleValue() > 5000){


            TransactionRejectedEvent rejected =
                    new TransactionRejectedEvent(
                            event.transactionId(),
                            "REJECTED"
                    );


            producer.rejected(rejected);


        }else{


            TransactionApprovedEvent approved =
                    new TransactionApprovedEvent(
                            event.transactionId(),
                            "APPROVED"
                    );


            producer.approved(approved);

        }

    }

}