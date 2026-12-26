package ru.aston.hometask.task3.decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee wrapped) {
        super(wrapped);
    }

    @Override
    public String description() {
        return wrapped.description() + " + sugar";
    }

    @Override
    public int cost() {
        return wrapped.cost() + 10;
    }
}