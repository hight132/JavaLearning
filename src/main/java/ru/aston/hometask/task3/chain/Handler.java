package ru.aston.hometask.task3.chain;

import java.util.List;

public abstract class Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public abstract List<String> handle(String request);

    protected List<String> passToNext(String request) {
        return next == null ? List.of() : next.handle(request);
    }
}