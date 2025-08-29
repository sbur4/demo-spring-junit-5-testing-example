package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ParameterizedTestExample {

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8}) // Add numbers you want to test
    void testEvenNumbers(int number) {
        assertTrue(number % 2 == 0); // Test all numbers are even
    }

    @ParameterizedTest
    @CsvSource({
            "Hello, 5",
            "JUnit, 5",
            "World, 5"
    })
    void testCsvInput(String word, int expectedLength) {
        assertEquals(expectedLength, word.length());
    }

    @ParameterizedTest
    @EnumSource(value = TimeUnit.class, names = {"SECONDS", "MINUTES"})
    void testEnumSource(TimeUnit timeUnit) {
        assertTrue(timeUnit == TimeUnit.SECONDS || timeUnit == TimeUnit.MINUTES);
    }

    @ParameterizedTest
    @MethodSource("stringProvider")
    void testMethodSource(String input) {
        assertTrue(input.length() > 3);
    }

    static Stream<String> stringProvider() {
        return Stream.of("JUnit", "Mockito", "Spring");
    }
}
