package ru.aston.hometask.task3.proxy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProxyTest {

    @Test
    void when_sameKeyFetchedTwice_then_delegateCalledOnce() {
        RealService real = new RealService();
        Service proxy = new CachingProxyService(real);

        assertEquals("Alpha", proxy.fetch("a"));
        assertEquals("Alpha", proxy.fetch("a"));
        assertEquals(1, real.callCount());
    }

    @Test
    void when_differentKeysFetched_then_delegateCalledForEach() {
        RealService real = new RealService();
        Service proxy = new CachingProxyService(real);

        proxy.fetch("a");
        proxy.fetch("b");

        assertEquals(2, real.callCount());
    }

    @Test
    void when_proxyUsed_then_callsLogged() {
        RealService real = new RealService();
        CachingProxyService proxy = new CachingProxyService(real);

        proxy.fetch("a");
        proxy.fetch("a");

        assertEquals(List.of("a", "a"), proxy.calls());
    }
}