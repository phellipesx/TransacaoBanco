package br.com.portfolio.transaction_service.service;


import br.com.portfolio.transaction_service.dto.CreateTransactionRequest;
import br.com.portfolio.transaction_service.dto.TransactionResponse;
import br.com.portfolio.transaction_service.entity.Transaction;
import br.com.portfolio.transaction_service.enums.StatusTransaction;
import br.com.portfolio.transaction_service.kafka.TransactionProducer;
import br.com.portfolio.transaction_service.kafka.event.TransactionCreatedEvent;
import br.com.portfolio.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class TransactionService {


    private final TransactionRepository repository;
    private final TransactionProducer producer;

    public TransactionResponse create(CreateTransactionRequest request){


        Transaction transaction = Transaction.builder()
                .clienteId(request.getClienteId())
                .valor(request.getValor())
                .estabelecimento(request.getEstabelecimento())
                .status(StatusTransaction.PENDING)
                .build();


        Transaction saved = repository.save(transaction);


        TransactionCreatedEvent event =
                new TransactionCreatedEvent(
                        saved.getId(),
                        saved.getClienteId(),
                        saved.getValor(),
                        saved.getEstabelecimento()
                );


        producer.send(event);


        return new TransactionResponse(
                saved.getId(),
                saved.getClienteId(),
                saved.getValor(),
                saved.getEstabelecimento(),
                saved.getStatus()
        );

    }

    public void updateStatus(UUID id, String status){


        Transaction transaction =
                repository.findById(id)
                        .orElseThrow();


        transaction.setStatus(
                StatusTransaction.valueOf(status)
        );


        repository.save(transaction);

    }

}