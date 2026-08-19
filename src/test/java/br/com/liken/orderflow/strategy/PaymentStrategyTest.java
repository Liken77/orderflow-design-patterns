package br.com.liken.orderflow.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentStrategyTest {
    private static final BigDecimal AMOUNT = new BigDecimal("100.00");

    @Test
    void shouldProcessPixPayment() {
        var result = new PixPayment().pay(AMOUNT);

        assertEquals("PIX", result.method());
        assertEquals(AMOUNT, result.amount());
        assertTrue(result.message().contains("confirmado"));
    }

    @Test
    void shouldProcessCardPayment() {
        var result = new CardPayment().pay(AMOUNT);

        assertEquals("CARTÃO", result.method());
        assertEquals(AMOUNT, result.amount());
        assertTrue(result.message().contains("autorizado"));
    }

    @Test
    void shouldGenerateBankSlip() {
        var result = new BankSlipPayment().pay(AMOUNT);

        assertEquals("BOLETO", result.method());
        assertEquals(AMOUNT, result.amount());
        assertTrue(result.message().contains("aguardando"));
    }

    @Test
    void shouldRejectInvalidPaymentAmount() {
        var payment = new PixPayment();

        assertThrows(
                IllegalArgumentException.class,
                () -> payment.pay(BigDecimal.ZERO));
    }
}
