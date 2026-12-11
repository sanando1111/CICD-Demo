package com.example.sample;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService();

    @Test
    public void greetsName() {
        assertEquals("Hello, Ada!", greetingService.greet("Ada"));
    }

    @Test
    public void trimsWhitespaceFromName() {
        assertEquals("Hello, Ada!", greetingService.greet("  Ada  "));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsBlankName() {
        greetingService.greet("  ");
    }
}
