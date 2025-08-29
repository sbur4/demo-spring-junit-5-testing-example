package org.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.MethodName.class)
class TestMethodOrderExample {

    @Test
    void testB() {
        System.out.println("testB executed");
    }

    @Test
    void testA() {
        System.out.println("testA executed");
    }

    @Test
    void testC() {
        System.out.println("testC executed");
    }
}
