package br.com.portfolio.transaction_service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class CreateTransactionRequest {


    @NotNull
    private Long clienteId;


    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal valor;


    @NotNull
    private String estabelecimento;

}