package br.com.portfolio.transaction_service.service;

import br.com.portfolio.transaction_service.entity.ProcessedEvent;
import br.com.portfolio.transaction_service.repository.ProcessedEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private final ProcessedEventRepository repository;

    public boolean alreadyProcessed(UUID eventId){

        return repository.existsById(eventId);

    }

    public void markAsProcessed(UUID eventId){

        repository.save(
                ProcessedEvent.builder()
                        .eventId(eventId)
                        .processedAt(LocalDateTime.now())
                        .build()
        );

    }

}