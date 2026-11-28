
package com.globalpop;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void testInvalidArgument() {
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalErr = System.err;

        try (PrintStream testErr =
                     new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {

            System.setErr(testErr);

            Main.main(new String[]{"abc"});

        } finally {
            System.setErr(originalErr);
        }

        String output = errorOutput.toString(StandardCharsets.UTF_8);

        assertTrue(output.contains("Invalid argument: abc"));
        assertTrue(output.contains("Enter a feature number from 1 to 32"));
    }

    @Test
    void testUnknownFeatureNumber() {
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        ByteArrayOutputStream normalOutput = new ByteArrayOutputStream();

        PrintStream originalErr = System.err;
        PrintStream originalOut = System.out;

        try (
                PrintStream testErr =
                        new PrintStream(errorOutput, true, StandardCharsets.UTF_8);
                PrintStream testOut =
                        new PrintStream(normalOutput, true, StandardCharsets.UTF_8)
        ) {
            System.setErr(testErr);
            System.setOut(testOut);

            Main.main(new String[]{"99"});

        } finally {
            System.setErr(originalErr);
            System.setOut(originalOut);
        }

        String error = errorOutput.toString(StandardCharsets.UTF_8);
        String output = normalOutput.toString(StandardCharsets.UTF_8);

        assertTrue(error.contains("Unknown feature number: 99"));
        assertTrue(output.contains("Starting Feature 99"));
        assertTrue(output.contains("GLOBALPOP EXECUTION COMPLETED"));
    }

    @Test
    void testMultipleInvalidAndUnknownArguments() {
        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalErr = System.err;

        try (PrintStream testErr =
                     new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {

            System.setErr(testErr);

            Main.main(new String[]{"hello", "100", "world"});

        } finally {
            System.setErr(originalErr);
        }

        String output = errorOutput.toString(StandardCharsets.UTF_8);

        assertTrue(output.contains("Invalid argument: hello"));
        assertTrue(output.contains("Unknown feature number: 100"));
        assertTrue(output.contains("Invalid argument: world"));
    }
}
