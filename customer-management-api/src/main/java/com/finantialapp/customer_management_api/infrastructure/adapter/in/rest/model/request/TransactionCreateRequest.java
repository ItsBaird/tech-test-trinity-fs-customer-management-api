package com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.model.request;

import com.finantialapp.customer_management_api.domain.enums.TransactionType;
import com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.validation.ValidTransactionRequest;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ValidTransactionRequest
public class TransactionCreateRequest {

    @NotNull(message = "Transaction type must not be null")
    private TransactionType transactionType;
    @NotNull(message = "Amount must not be null")
    @Positive(message = "Amount must be greater than 0")
    @Digits(integer = 16, fraction = 2, message = "Amount must have at most 2 decimal places")
    private BigDecimal amount;
    private Long sourceAccountId;
    private Long destinationAccountId;

}
