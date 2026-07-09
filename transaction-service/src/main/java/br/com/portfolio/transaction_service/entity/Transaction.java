package br.com.portfolio.transaction_service.entity;


import br.com.portfolio.transaction_service.enums.StatusTransaction;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    private Long clienteId;


    private BigDecimal valor;


    private String estabelecimento;


    @Enumerated(EnumType.STRING)
    private StatusTransaction status;


    private LocalDateTime createdAt;


    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
    }

}