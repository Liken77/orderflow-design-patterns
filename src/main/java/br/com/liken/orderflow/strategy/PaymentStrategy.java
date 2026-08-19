package br.com.liken.orderflow.strategy;

import java.math.BigDecimal;

@FunctionalInterface
public interface PaymentStrategy {
    PaymentResult pay(BigDecimal amount);
}
