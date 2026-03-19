package com.sweng.task;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void messageIsStable() {
        assertEquals("Java development environment is ready.", Main.message());
    }
}
