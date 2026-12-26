package ru.aston.hometask.task3.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StrategyTest {

    @Test
    void when_cardStrategySet_then_checkoutUsesCard() {
        Checkout checkout = new Checkout();
        checkout.setStrategy(new CardPayment());

        assertEquals("Card paid 100", checkout.pay(100));
    }

    @Test
    void when_strategySwitched_then_checkoutUsesNewStrategy() {
        Checkout checkout = new Checkout();
        checkout.setStrategy(new CardPayment());
        checkout.setStrategy(new CashPayment());

        assertEquals("Cash paid 100", checkout.pay(100));
    }

    @Test
    void when_strategyNotSet_then_throwsIllegalStateException() {
        assertThrows(IllegalStateException.class, () -> new Checkout().pay(100));
    }
}