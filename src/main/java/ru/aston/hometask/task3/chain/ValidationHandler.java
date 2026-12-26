package ru.aston.hometask.task3.chain;

import java.util.ArrayList;
import java.util.List;

public class ValidationHandler extends Handler {
    @Override
    public List<String> handle(String request) {
        if (request.isBlank()) {
            return List.of("validation:rejected");
        }
        List<String> result = new ArrayList<>();
        result.add("validation:ok");
        result.addAll(passToNext(request));
        return result;
    }
}