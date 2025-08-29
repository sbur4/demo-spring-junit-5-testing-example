package org.example;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

public class DynamicTestsExample {

    @TestFactory
    Stream<DynamicTest> dynamicTestsFromIntStream() {
        return IntStream.range(1, 5)
                .mapToObj(n -> dynamicTest("Test " + n, () -> assertTrue(n > 0)));
    }
}
