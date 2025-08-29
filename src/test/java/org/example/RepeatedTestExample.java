package org.example;

import org.junit.jupiter.api.RepeatedTest;

public class RepeatedTestExample {

    @RepeatedTest(5)
    void testRepeated() {
        System.out.println("This test will run 5 times");
    }
}
