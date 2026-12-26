package ru.aston.hometask.task3.chain;

import java.util.ArrayList;
import java.util.List;

public class AuthHandler extends Handler {
    @Override
    public List<String> handle(String request) {
        if (!request.startsWith("auth:")) {
            return List.of("auth:rejected");
        }
        List<String> result = new ArrayList<>();
        result.add("auth:ok");
        result.addAll(passToNext(request.substring("auth:".length())));
        return result;
    }
}