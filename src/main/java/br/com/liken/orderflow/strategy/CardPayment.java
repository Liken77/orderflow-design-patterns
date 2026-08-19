package br.com.liken.orderflow.strategy;

import java.math.BigDecimal;

public class CardPayment implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount) {
        return new PaymentResult(
                "CARTÃO",
                amount,
                "Pagamento autorizado no cartão.");
    }
}
