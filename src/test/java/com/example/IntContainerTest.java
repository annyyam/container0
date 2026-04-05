package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntContainerTest {

    @Test
    void testAddAndSize() {
        IntContainer container = new IntContainer();
        container.add(10);
        container.add(20);

        assertEquals(2, container.size());
    }

    @Test
    void testGet() {
        IntContainer container = new IntContainer();
        container.add(5);

        assertEquals(5, container.get(0));
    }

    @Test
    void testRemove() {
        IntContainer container = new IntContainer();
        container.add(1);
        container.add(2);

        container.remove(0);

        assertEquals(1, container.size());
        assertEquals(2, container.get(0));
    }

    @Test
    void testGetInvalidIndex() {
        IntContainer container = new IntContainer();

        assertThrows(IndexOutOfBoundsException.class, () -> container.get(0));
    }
}