package br.com.portfolio.transaction_service.repository;

import br.com.portfolio.transaction_service.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface TransactionRepository
        extends JpaRepository<Transaction, UUID> {


}
