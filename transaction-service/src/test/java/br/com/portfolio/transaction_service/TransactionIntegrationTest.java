package br.com.portfolio.transaction_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransactionIntegrationTest extends AbstractIntegrationTest {

    @Test
    void shouldStartContainers() {

        assert postgres.isRunning();

        assert kafka.isRunning();

    }

}