package br.com.portfolio.transaction_service.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

@Configuration
public class KafkaRetryConfig {

    @Bean
    public ThreadPoolTaskScheduler taskScheduler() {

        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();

        scheduler.setPoolSize(2);
        scheduler.setThreadNamePrefix("kafka-retry-");
        scheduler.initialize();

        return scheduler;

    }

    @Bean
    NewTopic approvedDlt() {

        return TopicBuilder
                .name("transaction-approved-dlt")
                .build();

    }

    @Bean
    NewTopic rejectedDlt() {

        return TopicBuilder
                .name("transaction-rejected-dlt")
                .build();

    }

}