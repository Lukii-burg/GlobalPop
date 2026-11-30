package com.globalpop.sprint3.General_Population_Totals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature26Test {

    private static Feature26 feature26;

    @BeforeAll
    static void init() {
        feature26 = new Feature26();
    }

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream testOut = new PrintStream(
                output, true, StandardCharsets.UTF_8)) {

            System.setOut(testOut);
            action.run();

        } finally {
            System.setOut(originalOut);
        }

        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testPrintPopulationReportZero() {
        String output = captureOutput(
                () -> feature26.printPopulationReport(0L)
        );

        assertTrue(output.contains("No population data available."));
    }

    @Test
    void testPrintPopulationReportNegative() {
        String output = captureOutput(
                () -> feature26.printPopulationReport(-50000L)
        );

        assertTrue(output.contains("No population data available."));
    }

    @Test
    void testPrintPopulationReportValid() {
        String output = captureOutput(
                () -> feature26.printPopulationReport(6078749450L)
        );

        assertTrue(output.contains("World Population: 6,078,749,450"));
        assertTrue(output.contains("------------------------------------------------------------------"));
    }

    @Test
    void testPrintPopulationReportOne() {
        String output = captureOutput(
                () -> feature26.printPopulationReport(1L)
        );

        assertTrue(output.contains("World Population: 1"));
    }
}