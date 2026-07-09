package br.com.portfolio.fraud_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class FraudServiceApplication {


    public static void main(String[] args) {

        SpringApplication.run(FraudServiceApplication.class, args);

    }

}
