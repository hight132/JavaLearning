package ru.aston.hometask.task3.decorator;

public class SimpleCoffee implements Coffee {
    @Override
    public String description() {
        return "Coffee";
    }

    @Override
    public int cost() {
        return 100;
    }
}