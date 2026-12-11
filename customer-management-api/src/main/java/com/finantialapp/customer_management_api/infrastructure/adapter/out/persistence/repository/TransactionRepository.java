package com.finantialapp.customer_management_api.infrastructure.adapter.out.persistence.repository;

import com.finantialapp.customer_management_api.infrastructure.adapter.out.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    // Movimientos donde la cuenta es origen o destino, del más reciente al más antiguo
    List<TransactionEntity> findBySourceAccountIdOrDestinationAccountIdOrderByTransactionDateDesc(
            Long sourceAccountId, Long destinationAccountId);

}
