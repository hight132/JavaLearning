package ru.aston.hometask.task3.adapter;

public class Adapter implements Target {
    private final Adaptee adaptee;

    public Adapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public String request() {
        return "adapted:" + adaptee.specificRequest();
    }
}