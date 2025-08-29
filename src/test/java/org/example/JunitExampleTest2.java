package org.example;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class JunitExampleTest2 {

    @Test
    void addition() {
        assertEquals(2, 2);
    }

    @Nested
    class StringTests {

        @Test
        void testNotEmpty() {
            assertFalse("JUnit".isEmpty());
        }

        @Test
        void testStartsWith() {
            assertTrue("JUnit".startsWith("J"));
        }
    }

    @Nested
    class NumberTests {

        @Test
        void testPositive() {
            assertTrue(10 > 0);
        }

        @Test
        void testNegative() {
            assertTrue(-10 < 0);
        }
    }
}
