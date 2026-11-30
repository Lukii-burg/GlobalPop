package com.globalpop.sprint2.capital;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature18Test {

    private final Feature18 feature18 = new Feature18();

    @Test
    @DisplayName("Should reject null continent")
    void testNullContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature18.getCapitalCitiesInContinent(null)
        );
    }

    @Test
    @DisplayName("Should reject empty continent")
    void testEmptyContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature18.getCapitalCitiesInContinent("")
        );
    }

    @Test
    @DisplayName("Should reject blank continent")
    void testBlankContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature18.getCapitalCitiesInContinent("   ")
        );
    }

    @Test
    @DisplayName("Should display a message when no capital cities are found")
    void testDisplayReportEmpty() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream testOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(testOut);

            feature18.displayReport(
                    Collections.emptyList(),
                    "Antarctica"
            );

        } finally {
            System.setOut(originalOut);
        }

        String report = output.toString(StandardCharsets.UTF_8);

        assertTrue(report.contains(
                "No capital cities found for continent: Antarctica"
        ));

        assertFalse(report.contains(
                "Total capital cities displayed:"
        ));
    }

}