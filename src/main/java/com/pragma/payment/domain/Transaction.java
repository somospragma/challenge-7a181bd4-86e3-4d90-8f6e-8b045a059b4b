package com.pragma.payment.domain;

public record Transaction(String operationId, String channel, double amount, String currency) {
}