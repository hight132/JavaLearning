package ru.aston.hometask.task3.proxy;

import java.util.Map;

public class RealService implements Service {
    private final Map<String, String> data = Map.of("a", "Alpha", "b", "Beta");
    private int callCount;

    @Override
    public String fetch(String key) {
        callCount++;
        return data.getOrDefault(key, "none");
    }

    public int callCount() {
        return callCount;
    }
}