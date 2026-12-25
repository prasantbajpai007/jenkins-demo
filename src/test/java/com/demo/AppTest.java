package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    void testGreeting() {
        App app = new App();
        assertEquals("Hello Jenkins CI/CD!", app.getGreeting());
    }
}