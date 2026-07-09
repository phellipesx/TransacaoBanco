package br.com.portfolio.transaction_service.controller;

import br.com.portfolio.transaction_service.dto.CreateTransactionRequest;
import br.com.portfolio.transaction_service.dto.TransactionResponse;
import br.com.portfolio.transaction_service.entity.Transaction;
import br.com.portfolio.transaction_service.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@Tag(
        name = "Transactions",
        description = "Endpoints responsáveis pelo processamento de transações bancárias."
)
public class TransactionController {

    private final TransactionService service;

    @Operation(
            summary = "Criar transação",
            description = """
                    Cria uma nova transação bancária.

                    Fluxo:
                    - Persiste a transação no PostgreSQL
                    - Publica um evento no Kafka (transaction-created)
                    - O fraud-service analisa a transação
                    - O status é atualizado posteriormente para APPROVED ou REJECTED
                    """,
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Transação criada com sucesso",
                            content = @Content(
                                    schema = @Schema(implementation = Transaction.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Dados inválidos"
                    )
            }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(
            @RequestBody @Valid CreateTransactionRequest request
    ) {

        return service.create(request);

    }

}