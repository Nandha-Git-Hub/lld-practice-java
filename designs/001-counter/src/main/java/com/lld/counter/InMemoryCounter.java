package com.lld.counter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class InMemoryCounter implements Counter {

    private final Map<String, Integer> counts = new HashMap<>();

    @Override
    public void increment(String key) {
        String k = requireKey(key);
        counts.put(k, get(k) + 1);
    }

    @Override
    public void decrement(String key) {
        String k = requireKey(key);
        int next = Math.max(0, get(k) - 1);
        counts.put(k, next);
    }

    @Override
    public int get(String key) {
        String k = requireKey(key);
        return counts.getOrDefault(k, 0);
    }

    private String requireKey(String key) {
        String k = Objects.requireNonNull(key, "key must not be null").trim();
        if (k.isEmpty()) {
            throw new IllegalArgumentException("key must not be blank");
        }
        return k;
    }
}
