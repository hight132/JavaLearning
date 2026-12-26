package ru.aston.hometask.task3.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public String pay(int amount) {
        return "Cash paid " + amount;
    }
}