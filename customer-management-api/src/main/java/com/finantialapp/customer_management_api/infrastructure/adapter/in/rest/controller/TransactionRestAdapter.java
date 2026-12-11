package com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.controller;

import com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.model.request.TransactionCreateRequest;
import com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.model.response.TransactionResponse;
import com.finantialapp.customer_management_api.infrastructure.adapter.in.rest.assembler.TransactionResponseAssembler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionRestAdapter {

    private final TransactionResponseAssembler transactionResponseAssembler;

    @GetMapping("/api/getAll")
    public List<TransactionResponse> findAllTransactions() {
        return transactionResponseAssembler.findAllEnriched();
    }

    @GetMapping("/api/getById/{id}")
    public TransactionResponse findById(@PathVariable Long id) {
        return transactionResponseAssembler.findEnrichedById(id);
    }

    @GetMapping("/api/getByAccount/{accountId}")
    public List<TransactionResponse> findByAccount(@PathVariable Long accountId) {
        return transactionResponseAssembler.findEnrichedByAccountId(accountId);
    }

    @PostMapping("/api/create")
    public TransactionResponse createTransaction(
            @Valid @RequestBody TransactionCreateRequest request) {
        return transactionResponseAssembler.saveAndEnrich(request);
    }
}