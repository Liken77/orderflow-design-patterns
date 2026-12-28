package br.com.liken.orderflow.facade;

import br.com.liken.orderflow.strategy.PaymentResult;
import br.com.liken.orderflow.strategy.PaymentStrategy;
import br.com.liken.orderflow.strategy.PixPayment;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderFacadeTest {
    private final OrderFacade orderFacade = new OrderFacade();

    @Test
    void shouldFinishOrderWithTheSelectedStrategy() {
        var result = orderFacade.finishOrder(
                "Pedro",
                new BigDecimal("250.00"),
                new PixPayment());

        assertEquals("PIX", result.method());
        assertEquals(new BigDecimal("250.00"), result.amount());
    }

    @Test
    void shouldAcceptAnotherStrategyWithoutChangingTheFacade() {
        PaymentStrategy customStrategy = amount ->
                new PaymentResult("CARTEIRA DIGITAL", amount, "Pagamento aprovado.");

        var result = orderFacade.finishOrder(
                "Maria",
                new BigDecimal("80.50"),
                customStrategy);

        assertEquals("CARTEIRA DIGITAL", result.method());
    }

    @Test
    void shouldRejectBlankCustomerName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> orderFacade.finishOrder(" ", BigDecimal.TEN, new PixPayment()));
    }

    @Test
    void shouldRejectInvalidOrderAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> orderFacade.finishOrder("Pedro", BigDecimal.ZERO, new PixPayment()));
    }

    @Test
    void shouldRejectAmountsThatRoundToZeroBeforeCallingPaymentStrategy() {
        PaymentStrategy shouldNotRun = amount -> {
            throw new AssertionError("A estratégia não deve receber um valor arredondado para zero");
        };

        assertThrows(
                IllegalArgumentException.class,
                () -> orderFacade.finishOrder("Pedro", new BigDecimal("0.005"), shouldNotRun));
    }

    @Test
    void shouldNormalizeSmallValidAmountBeforeCallingPaymentStrategy() {
        PaymentStrategy strategy = amount -> {
            assertEquals(new BigDecimal("0.01"), amount);
            return new PaymentResult("PIX", amount, "Pagamento confirmado.");
        };

        assertEquals(new BigDecimal("0.01"),
                orderFacade.finishOrder("Pedro", new BigDecimal("0.006"), strategy).amount());
    }
}
