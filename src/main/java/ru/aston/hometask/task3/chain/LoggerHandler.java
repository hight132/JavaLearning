package ru.aston.hometask.task3.chain;

import java.util.ArrayList;
import java.util.List;

public class LoggerHandler extends Handler {
    @Override
    public List<String> handle(String request) {
        List<String> result = new ArrayList<>();
        result.add("log:" + request);
        result.addAll(passToNext(request));
        return result;
    }
}