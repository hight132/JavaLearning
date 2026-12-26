package ru.aston.hometask.task3.strategy;

public class CardPayment implements PaymentStrategy {
    @Override
    public String pay(int amount) {
        return "Card paid " + amount;
    }
}