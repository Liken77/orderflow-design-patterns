package br.com.liken.orderflow.strategy;

import java.math.BigDecimal;

public class PixPayment implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount) {
        return new PaymentResult(
                "PIX",
                amount,
                "Pagamento aprovado e confirmado via PIX.");
    }
}
