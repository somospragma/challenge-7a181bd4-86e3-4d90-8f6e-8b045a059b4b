package com.pragma.payment.domain;

import java.util.Currency;

public class TransactionValidator {

    public boolean isValid(Transaction transaction) {
        return transaction.amount() > 0 && Currency.getAvailableCurrencies().contains(transaction.currency());
    }

    public boolean isDuplicate(Transaction transaction, Transaction existingTransaction) {
        return transaction.operationId().equals(existingTransaction.operationId()) && transaction.channel().equals(existingTransaction.channel());
    }
}