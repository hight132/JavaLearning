package ru.aston.hometask.task3.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdapterTest {

    @Test
    void when_adapterRequestCalled_then_adapteeMethodInvoked() {
        Target target = new Adapter(new Adaptee());

        assertEquals("adapted:specific", target.request());
    }
}