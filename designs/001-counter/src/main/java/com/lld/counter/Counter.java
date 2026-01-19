package com.lld.counter;

public interface Counter {
    void increment(String key);
    void decrement(String key);
    int get(String key);
}
