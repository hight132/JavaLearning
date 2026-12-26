package ru.aston.hometask.task3.chain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChainTest {

    private Handler buildChain() {
        Handler auth = new AuthHandler();
        auth.setNext(new ValidationHandler()).setNext(new LoggerHandler());
        return auth;
    }

    @Test
    void when_requestPassesAllHandlers_then_allStepsRecorded() {
        assertEquals(
                List.of("auth:ok", "validation:ok", "log:hello"),
                buildChain().handle("auth:hello"));
    }

    @Test
    void when_requestHasNoAuth_then_chainStopsAtAuth() {
        assertEquals(
                List.of("auth:rejected"),
                buildChain().handle("hello"));
    }

    @Test
    void when_requestIsBlankAfterAuth_then_chainStopsAtValidation() {
        assertEquals(
                List.of("auth:ok", "validation:rejected"),
                buildChain().handle("auth:   "));
    }
}