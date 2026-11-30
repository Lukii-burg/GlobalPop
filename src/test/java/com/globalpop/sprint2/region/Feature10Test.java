package com.globalpop.sprint2.region;

import com.globalpop.model.City;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature10Test {

    private final Feature10 feature10 = new Feature10();

    @Test
    @DisplayName("Should reject null country name")
    void testNullCountryName() {

        assertThrows(
                IllegalArgumentException.class,
                () -> feature10.getCitiesByCountry(null)
        );
    }

    @Test
    @DisplayName("Should reject empty country name")
    void testEmptyCountryName() {

        assertThrows(
                IllegalArgumentException.class,
                () -> feature10.getCitiesByCountry("")
        );
    }

    @Test
    @DisplayName("Should reject blank country name")
    void testBlankCountryName() {

        assertThrows(
                IllegalArgumentException.class,
                () -> feature10.getCitiesByCountry("   ")
        );
    }

    @Test
    @DisplayName("Should display a message when no cities are found")
    void testGenerateReportWithEmptyCities() {

        Feature10 feature = new Feature10() {
            @Override
            public List<City> getCitiesByCountry(String countryName) {
                return List.of();
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream testOut =
                     new PrintStream(output, true, StandardCharsets.UTF_8)) {

            System.setOut(testOut);
            feature.generateAndDisplayReport();

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString(StandardCharsets.UTF_8);

        assertTrue(result.contains("REPORT 10"));
        assertTrue(result.contains("No cities found for country: Myanmar"));
        assertTrue(result.contains("Total Cities Listed: 0"));
    }

    @Test
    @DisplayName("Should display valid city information")
    void testGenerateReportWithValidCities() {

        Feature10 feature = new Feature10() {
            @Override
            public List<City> getCitiesByCountry(String countryName) {
                return List.of(
                        new City("Yangon", "Myanmar", "Yangon", 5000000),
                        new City("Mandalay", "Myanmar", "Mandalay", 1200000)
                );
            }
        };

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream testOut =
                     new PrintStream(output, true, StandardCharsets.UTF_8)) {

            System.setOut(testOut);
            feature.generateAndDisplayReport();

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString(StandardCharsets.UTF_8);

        assertTrue(result.contains("REPORT 10"));
        assertTrue(result.contains("Yangon"));
        assertTrue(result.contains("Mandalay"));
        assertTrue(result.contains("5,000,000"));
        assertTrue(result.contains("Total Cities Listed: 2"));
    }

    @Test
    @DisplayName("Should handle database errors")
    void testGenerateReportHandlesSQLException() {

        Feature10 feature = new Feature10() {
            @Override
            public List<City> getCitiesByCountry(String countryName)
                    throws SQLException {
                throw new SQLException("Test database error");
            }
        };

        ByteArrayOutputStream errorOutput = new ByteArrayOutputStream();
        PrintStream originalErr = System.err;

        try (PrintStream testErr =
                     new PrintStream(errorOutput, true, StandardCharsets.UTF_8)) {

            System.setErr(testErr);
            feature.generateAndDisplayReport();

        } finally {
            System.setErr(originalErr);
        }

        String result = errorOutput.toString(StandardCharsets.UTF_8);

        assertTrue(result.contains("Database error in Feature 10"));
        assertTrue(result.contains("Test database error"));
    }

}