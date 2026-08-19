package br.com.liken.orderflow.strategy;

import java.math.BigDecimal;

public class BankSlipPayment implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount) {
        return new PaymentResult(
                "BOLETO",
                amount,
                "Boleto gerado e aguardando pagamento.");
    }
}
