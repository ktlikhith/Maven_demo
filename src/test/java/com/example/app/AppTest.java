package com.example.app;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testAdd() {
        assertEquals(12, App.add(5, 7));
    }

    @Test
    public void testAddNegative() {
        assertEquals(-2, App.add(-5, 3));
    }
}
