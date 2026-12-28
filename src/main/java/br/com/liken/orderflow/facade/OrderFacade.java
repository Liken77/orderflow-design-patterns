package br.com.liken.orderflow.facade;

import br.com.liken.orderflow.singleton.SystemConfiguration;
import br.com.liken.orderflow.strategy.PaymentResult;
import br.com.liken.orderflow.strategy.PaymentStrategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

public class OrderFacade {
    private static final NumberFormat CURRENCY_FORMAT =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public PaymentResult finishOrder(
            String customer,
            BigDecimal amount,
            PaymentStrategy paymentStrategy) {
        validate(customer, amount, paymentStrategy);

        var normalizedAmount = amount.setScale(2, RoundingMode.HALF_EVEN);
        if (normalizedAmount.signum() <= 0) {
            throw new IllegalArgumentException("O valor do pedido deve ser maior que zero após arredondamento");
        }
        var paymentResult = paymentStrategy.pay(normalizedAmount);
        var configuration = SystemConfiguration.getInstance();

        System.out.printf("=== %s ===%n", configuration.applicationName());
        System.out.printf("Cliente: %s%n", customer.trim());
        System.out.printf("Valor do pedido: %s%n", CURRENCY_FORMAT.format(normalizedAmount));
        System.out.printf("Forma de pagamento: %s%n", paymentResult.method());
        System.out.println(paymentResult.message());
        System.out.println("Pedido finalizado com sucesso.");

        return paymentResult;
    }

    private void validate(
            String customer,
            BigDecimal amount,
            PaymentStrategy paymentStrategy) {
        if (customer == null || customer.isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("O valor do pedido deve ser maior que zero");
        }
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("A forma de pagamento é obrigatória");
        }
    }
}
