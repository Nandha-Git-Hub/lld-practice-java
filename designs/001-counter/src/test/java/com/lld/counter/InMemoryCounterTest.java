package com.lld.counter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryCounterTest {

    @Test
    void unknownKeyStartsAtZero() {
        Counter c = new InMemoryCounter();
        assertEquals(0, c.get("a"));
    }

    @Test
    void incrementIncreasesValue() {
        Counter c = new InMemoryCounter();
        c.increment("a");
        c.increment("a");
        assertEquals(2, c.get("a"));
    }

    @Test
    void decrementDoesNotGoBelowZero() {
        Counter c = new InMemoryCounter();

        c.decrement("a");
        assertEquals(0, c.get("a"));

        c.increment("a");
        c.decrement("a");
        c.decrement("a");
        assertEquals(0, c.get("a"));
    }

    @Test
    void blankKeyIsRejected() {
        Counter c = new InMemoryCounter();
        assertThrows(IllegalArgumentException.class, () -> c.get("   "));
    }

    @Test
    void nullKeyIsRejected() {
        Counter c = new InMemoryCounter();
        assertThrows(NullPointerException.class, () -> c.get(null));
    }
}
