package com.pragma.payment.application;

import com.pragma.payment.domain.Transaction;
import com.pragma.payment.domain.TransactionValidator;
import com.pragma.payment.infrastructure.ReactiveTransactionRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TransactionService {

    private final TransactionValidator validator;
    private final ReactiveTransactionRepository repository;

    public TransactionService(TransactionValidator validator, ReactiveTransactionRepository repository) {
        this.validator = validator;
        this.repository = repository;
    }

    public Mono<Transaction> processTransaction(Transaction transaction) {
        return repository.findByOperationIdAndChannel(transaction.operationId(), transaction.channel())
           .filter(existing ->!validator.isDuplicate(transaction, existing))
           .switchIfEmpty(Mono.defer(() -> {
                if (validator.isValid(transaction)) {
                    return repository.save(transaction);
                } else {
                    return Mono.error(new IllegalArgumentException("Invalid transaction"));
                }
            }))
           .onErrorResume(e -> Mono.empty());
    }
}