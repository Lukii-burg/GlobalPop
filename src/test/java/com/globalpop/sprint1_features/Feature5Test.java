package com.globalpop.sprint1_features;

import com.globalpop.model.Country;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature5Test {

    private final Feature5 feature5 = new Feature5();

    private static final String TEST_CONTINENT = "Asia";

    private List<Country> createSampleCountries() {
        return new ArrayList<>(Arrays.asList(
                new Country("CHN", "China", "Asia",
                        "Eastern Asia", 1400000000L, "Beijing"),
                new Country("IND", "India", "Asia",
                        "Southern Asia", 1380000000L, "New Delhi"),
                new Country("IDN", "Indonesia", "Asia",
                        "Southeast Asia", 273000000L, "Jakarta")
        ));
    }

    private String captureReport(
            String continent,
            List<Country> countries,
            int limit
    ) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream testOut = new PrintStream(
                output, true, StandardCharsets.UTF_8
        )) {
            System.setOut(testOut);

            feature5.displayReport(continent, countries, limit);

        } finally {
            System.setOut(originalOut);
        }

        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("Should reject null continent")
    void testNullContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature5.getTopPopulatedCountriesInContinent(null, 5)
        );
    }

    @Test
    @DisplayName("Should reject empty continent")
    void testEmptyContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature5.getTopPopulatedCountriesInContinent("", 5)
        );
    }

    @Test
    @DisplayName("Should reject blank continent")
    void testBlankContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature5.getTopPopulatedCountriesInContinent("   ", 5)
        );
    }

    @Test
    @DisplayName("Should reject zero limit")
    void testZeroLimit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature5.getTopPopulatedCountriesInContinent("Asia", 0)
        );
    }

    @Test
    @DisplayName("Should reject negative limit")
    void testNegativeLimit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature5.getTopPopulatedCountriesInContinent("Asia", -1)
        );
    }

    @Test
    @DisplayName("Should display a message when country list is null")
    void testDisplayReportNullList() {
        String report = captureReport(TEST_CONTINENT, null, 5);

        assertTrue(report.contains("No countries found for continent: Asia"));
        assertTrue(report.contains("Countries displayed: 0"));
        assertTrue(report.contains("Feature 5 completed."));
    }

    @Test
    @DisplayName("Should display a message when country list is empty")
    void testDisplayReportEmptyList() {
        String report = captureReport(
                TEST_CONTINENT,
                new ArrayList<>(),
                5
        );

        assertTrue(report.contains("No countries found for continent: Asia"));
        assertTrue(report.contains("Countries displayed: 0"));
    }

    @Test
    @DisplayName("Should display valid country records")
    void testDisplayReportValidCountries() {
        List<Country> countries = createSampleCountries();

        String report = captureReport(TEST_CONTINENT, countries, 3);

        assertTrue(report.contains("REPORT 5: TOP 3 POPULATED COUNTRIES IN ASIA"));
        assertTrue(report.contains("China"));
        assertTrue(report.contains("India"));
        assertTrue(report.contains("Indonesia"));
        assertTrue(report.contains("Beijing"));
        assertTrue(report.contains("New Delhi"));
        assertTrue(report.contains("Jakarta"));
        assertTrue(report.contains("Countries displayed: 3"));
    }

    @Test
    @DisplayName("Should display N/A when capital is null")
    void testDisplayReportNullCapital() {
        List<Country> countries = new ArrayList<>();
        countries.add(new Country(
                "AAA", "Test Country", "Asia",
                "Test Region", 100000L, null
        ));

        String report = captureReport(TEST_CONTINENT, countries, 1);

        assertTrue(report.contains("Test Country"));
        assertTrue(report.contains("N/A"));
        assertTrue(report.contains("Countries displayed: 1"));
    }

    @Test
    @DisplayName("Should display N/A when capital is blank")
    void testDisplayReportBlankCapital() {
        List<Country> countries = new ArrayList<>();
        countries.add(new Country(
                "BBB", "Another Country", "Asia",
                "Test Region", 50000L, "   "
        ));

        String report = captureReport(TEST_CONTINENT, countries, 1);

        assertTrue(report.contains("Another Country"));
        assertTrue(report.contains("N/A"));
    }

    @Test
    @DisplayName("Should safely skip null country entries")
    void testDisplayReportContainsNullCountry() {
        List<Country> countries = createSampleCountries();
        countries.add(null);

        String report = captureReport(TEST_CONTINENT, countries, 4);

        assertTrue(report.contains("China"));
        assertTrue(report.contains("India"));
        assertTrue(report.contains("Indonesia"));
        assertTrue(report.contains("Countries displayed: 3"));
    }
}