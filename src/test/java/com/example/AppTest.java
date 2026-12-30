package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void greetsByName() {
        assertEquals("Hello, GitHub!", App.greet("GitHub"));
    }

    @Test
    void greetsWorldWhenNameIsMissing() {
        assertEquals("Hello, World!", App.greet(null));
        assertEquals("Hello, World!", App.greet("  "));
    }

    @Test
    void addsNumbers() {
        assertEquals(5, App.add(2, 3));
    }
}
