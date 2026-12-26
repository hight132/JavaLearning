package ru.aston.hometask.task3.proxy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CachingProxyService implements Service {
    private final Service delegate;
    private final Map<String, String> cache = new HashMap<>();
    private final List<String> calls = new ArrayList<>();

    public CachingProxyService(Service delegate) {
        this.delegate = delegate;
    }

    @Override
    public String fetch(String key) {
        calls.add(key);
        return cache.computeIfAbsent(key, delegate::fetch);
    }

    public List<String> calls() {
        return List.copyOf(calls);
    }
}