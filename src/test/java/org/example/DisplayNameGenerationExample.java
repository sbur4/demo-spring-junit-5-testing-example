package org.example;

import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class) // Replace underscores with spaces
class DisplayNameGenerationExample {

    @Test
    void test_with_display_name_generation() {
        assertEquals(5, 2 + 3);
    }
}
