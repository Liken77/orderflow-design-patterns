package br.com.liken.orderflow.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record PaymentResult(String method, BigDecimal amount, String message) {
    public PaymentResult {
        Objects.requireNonNull(method, "A forma de pagamento é obrigatória");
        Objects.requireNonNull(amount, "O valor do pagamento é obrigatório");
        Objects.requireNonNull(message, "A mensagem do pagamento é obrigatória");

        if (method.isBlank()) {
            throw new IllegalArgumentException("A forma de pagamento é obrigatória");
        }
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero");
        }
        if (message.isBlank()) {
            throw new IllegalArgumentException("A mensagem do pagamento é obrigatória");
        }

        amount = amount.setScale(2, RoundingMode.HALF_EVEN);
    }
}
