package com.globalpop.sprint3.General_Population_Totals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature27Test {

    private static Feature27 feature27;

    @BeforeAll
    static void init() {
        feature27 = new Feature27();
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
                () -> feature27.printPopulationReport("Antarctica", 0L)
        );

        assertTrue(output.contains(
                "No population data available for Antarctica."
        ));
    }

    @Test
    void testPrintPopulationReportNegative() {
        String output = captureOutput(
                () -> feature27.printPopulationReport("Europe", -50000L)
        );

        assertTrue(output.contains(
                "No population data available for Europe."
        ));
    }

    @Test
    void testPrintPopulationReportValid() {
        String output = captureOutput(
                () -> feature27.printPopulationReport("Asia", 3705025700L)
        );

        assertTrue(output.contains("Asia Population: 3,705,025,700"));
        assertTrue(output.contains("------------------------------------------------------------------"));
    }

    @Test
    void testPrintPopulationReportOne() {
        String output = captureOutput(
                () -> feature27.printPopulationReport("Asia", 1L)
        );

        assertTrue(output.contains("Asia Population: 1"));
    }
}