package br.com.liken.orderflow;

import br.com.liken.orderflow.facade.OrderFacade;
import br.com.liken.orderflow.singleton.SystemConfiguration;
import br.com.liken.orderflow.strategy.BankSlipPayment;
import br.com.liken.orderflow.strategy.CardPayment;
import br.com.liken.orderflow.strategy.PixPayment;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        var orderFacade = new OrderFacade();

        orderFacade.finishOrder(
                "Pedro",
                new BigDecimal("250.00"),
                new PixPayment());

        System.out.println();

        orderFacade.finishOrder(
                "Maria",
                new BigDecimal("399.90"),
                new CardPayment());

        System.out.println();

        orderFacade.finishOrder(
                "João",
                new BigDecimal("129.99"),
                new BankSlipPayment());

        var firstConfiguration = SystemConfiguration.getInstance();
        var secondConfiguration = SystemConfiguration.getInstance();

        System.out.printf("%nSingleton reutilizado: %s%n", firstConfiguration == secondConfiguration);
    }
}
