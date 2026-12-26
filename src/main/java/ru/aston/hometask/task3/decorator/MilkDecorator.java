package ru.aston.hometask.task3.decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee wrapped) {
        super(wrapped);
    }

    @Override
    public String description() {
        return wrapped.description() + " + milk";
    }

    @Override
    public int cost() {
        return wrapped.cost() + 30;
    }
}