package br.com.portfolio.transaction_service.dto;

import br.com.portfolio.transaction_service.enums.StatusTransaction;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionResponse(

        UUID id,

        Long clienteId,

        BigDecimal valor,

        String estabelecimento,

        StatusTransaction status

) {
}
