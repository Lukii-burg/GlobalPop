package com.globalpop.sprint2.world;

import com.globalpop.model.City;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature8Test {

    private static Feature8 feature8;
    private static List<City> validCities;

    private static final String TEST_CONTINENT = "Asia";

    @BeforeAll
    static void init() {

        feature8 = new Feature8();

        validCities = new ArrayList<>(List.of(
                new City("Mumbai (Bombay)", "India",
                        "Maharashtra", 10500000),
                new City("Seoul", "South Korea",
                        "Seoul", 9981619),
                new City("Shanghai", "China",
                        "Shanghai", 9696300),
                new City("Jakarta", "Indonesia",
                        "Jakarta Raya", 9604900),
                new City("Karachi", "Pakistan",
                        "Sindh", 9269265)
        ));
    }

    /**
     * Captures console output for testing.
     */
    private String captureOutput(Runnable action) {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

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
    void testDisplayReportNull() {

        String output = captureOutput(
                () -> feature8.displayReport(null, TEST_CONTINENT)
        );

        assertTrue(output.contains(
                "No cities found for continent: \"Asia\""
        ));
    }

    @Test
    void testDisplayReportEmpty() {

        String output = captureOutput(
                () -> feature8.displayReport(
                        List.of(), TEST_CONTINENT
                )
        );

        assertTrue(output.contains(
                "No cities found for continent: \"Asia\""
        ));
    }

    @Test
    void testDisplayReportContainsNull() {

        List<City> citiesWithNull =
                new ArrayList<>(validCities);

        citiesWithNull.add(null);

        String output = captureOutput(
                () -> feature8.displayReport(
                        citiesWithNull, TEST_CONTINENT
                )
        );

        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("Karachi"));
    }

    @Test
    void testDisplayReportValid() {

        String output = captureOutput(
                () -> feature8.displayReport(
                        validCities, TEST_CONTINENT
                )
        );

        assertTrue(output.contains("Report 8"));
        assertTrue(output.contains("ASIA"));
        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("Seoul"));
        assertTrue(output.contains("Shanghai"));
        assertTrue(output.contains("Jakarta"));
        assertTrue(output.contains("Karachi"));
    }

    @Test
    void testDisplayReportContainsPopulationValues() {

        String output = captureOutput(
                () -> feature8.displayReport(
                        validCities, TEST_CONTINENT
                )
        );

        assertTrue(output.contains("10,500,000"));
        assertTrue(output.contains("9,981,619"));
        assertTrue(output.contains("9,696,300"));
    }

    @Test
    void testGetCitiesInContinentRejectsNull() {

        assertThrows(
                IllegalArgumentException.class,
                () -> feature8.getCitiesInContinent(null)
        );
    }

    @Test
    void testGetCitiesInContinentRejectsBlank() {

        assertThrows(
                IllegalArgumentException.class,
                () -> feature8.getCitiesInContinent("   ")
        );
    }
}