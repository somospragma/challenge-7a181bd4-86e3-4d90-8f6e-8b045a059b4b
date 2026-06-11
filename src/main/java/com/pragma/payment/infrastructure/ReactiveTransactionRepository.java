package com.pragma.payment.infrastructure;

import com.pragma.payment.domain.Transaction;
import reactor.core.publisher.Mono;

public interface ReactiveTransactionRepository {
    Mono<Transaction> save(Transaction transaction);
    Mono<Transaction> findByOperationIdAndChannel(String operationId, String channel);
}