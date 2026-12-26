package ru.aston.hometask.task3.strategy;

public class Checkout {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public String pay(int amount) {
        if (strategy == null) {
            throw new IllegalStateException("Strategy not set");
        }
        return strategy.pay(amount);
    }
}