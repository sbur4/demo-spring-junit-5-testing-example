package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.condition.DisabledIf;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ArgumentCountValidationMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static java.time.Duration.ofMillis;
import static java.time.Duration.ofMinutes;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

//@ExtendWith(LoggingExtension.class)
public class JunitExampleTest {

//    @TestTemplate
//    @BeforeParameterizedClassInvocation
//    @AfterParameterizedClassInvocation
//    @ClassTemplate
//    @AutoClose
//    @TempDir
//    @RegisterExtension

    @BeforeAll
    static void initAll() {
        System.out.println("Before all tests");
    }

    @AfterAll
    static void destroyAll() {
        System.out.println("After all tests");
    }

    @BeforeEach
    void init() {
        System.out.println("Before each test");
    }

    @BeforeEach
    void destroy() {
        System.out.println("After each test");
    }

    @Tag("addition")
    @Test
    @DisplayName("Addition Test")
    void addition() {
        assertEquals(2, 2);
    }

    @Tag("secondary")
    @Test
    void secondary() {
        assertEquals(2, 2);
    }

    @Tag("secondary")
    @Test
    void secondary2() {
        assertEquals(2, 2);
    }

    //---------------------------------
    @Test
    @Disabled("Feature not yet implemented")
    @DisplayName("Disabled Test")
    void disabledTest() {
        System.out.println("This test is disabled");
    }

    @Test
//    @EnabledOnOs(OS.WINDOWS) // Run only on Windows
    @EnabledOnOs(OS.MAC)
    void testOnWindows() {
        assertTrue(true);
    }

    //---------------------------------
    @Fast
    @Test
    void testTags() {
        assertTrue(true);
    }

    @FastTest
    void testTags2() {
        assertTrue(true);
    }

    //---------------------------------
    @Test
    void abortedTest() {
        assumeTrue("abc".contains("Z"));
        fail("test should have been aborted");
    }

    //---------------------------------
    @Test
    void groupedAssertions() {
        // In a grouped assertion all assertions are executed, and all
        // failures will be reported together.
        assertAll("person",
                () -> assertEquals("Jane", "Jane"),
                () -> assertEquals("Doe", "Doe")
        );
    }

    //---------------------------------
    @Test
    void exceptionTesting() {
        Throwable exception = assertThrows(Exception.class, () ->
                toDo());
        assertEquals("/ by zero", exception.getMessage());
    }

    private void toDo() {
        double d = 1 / 0;
    }

    //---------------------------------
    @Test
    void timeoutNotExceeded() {
        // The following assertion succeeds.
        assertTimeout(ofMinutes(2), () -> {
            // Perform task that takes less than 2 minutes.
        });
    }

    @Test
    void timeoutExceededWithPreemptiveTermination() {
        // The following assertion fails with an error message similar to:
        // execution timed out after 10 ms
        assertTimeoutPreemptively(ofMillis(10), () -> {
            // Simulate task that takes more than 10 ms.
            new CountDownLatch(1).await();
        });
    }

    //---------------------------------
    @Test
    @EnabledIf("customCondition")
    void enabled() {
        // ...
    }

    @Test
    @DisabledIf("customCondition")
    void disabled() {
        // ...
    }

    boolean customCondition() {
        return true;
    }

    //---------------------------------

    @ParameterizedTest
    @NullAndEmptySource
    @NullSource
    @EmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    void nullEmptyAndBlankStrings(String text) {
        assertTrue(text == null || text.trim().isEmpty());
    }

    @ParameterizedTest(argumentCountValidation = ArgumentCountValidationMode.STRICT)
    @CsvSource({"42, -666"})
    void testWithArgumentCountValidation(int number) {
        assertTrue(number > 0);
    }

    //---------------------------------
    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    void failsIfExecutionTimeExceeds500MillisecondsInSeparateThread() {
        // fails if execution time exceeds 500 milliseconds, the test code is executed in a separate thread
    }
    //---------------------------------
}
