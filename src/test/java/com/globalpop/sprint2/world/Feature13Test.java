package com.globalpop.sprint2.world;

import com.globalpop.model.City;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature13Test {

    private static Feature13 feature13;
    private static List<City> validCities;

    private static final String TEST_CONTINENT = "Asia";
    private static final int TEST_LIMIT = 5;

    @BeforeAll
    static void init() {
        feature13 = new Feature13();

        validCities = new ArrayList<>(List.of(
                new City("Mumbai (Bombay)", "India", "Maharashtra", 10500000),
                new City("Seoul", "South Korea", "Seoul", 9981619),
                new City("Shanghai", "China", "Shanghai", 9696300),
                new City("Jakarta", "Indonesia", "Jakarta Raya", 9604900),
                new City("Karachi", "Pakistan", "Sindh", 9269265)
        ));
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
    void testDisplayReportNull() {
        String output = captureOutput(
                () -> feature13.displayReport(
                        null, TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains(
                "No cities found for continent: Asia"
        ));
    }

    @Test
    void testDisplayReportEmpty() {
        String output = captureOutput(
                () -> feature13.displayReport(
                        List.of(), TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains(
                "No cities found for continent: Asia"
        ));
    }

    @Test
    void testDisplayReportContainsNull() {
        List<City> citiesWithNull = new ArrayList<>(validCities);
        citiesWithNull.add(null);

        String output = captureOutput(
                () -> feature13.displayReport(
                        citiesWithNull, TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("Karachi"));
        assertTrue(output.contains("Total cities displayed: 5"));
    }

    @Test
    void testDisplayReportValid() {
        String output = captureOutput(
                () -> feature13.displayReport(
                        validCities, TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains("TOP 5 POPULATED CITIES"));
        assertTrue(output.contains("ASIA"));
        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("Seoul"));
        assertTrue(output.contains("Shanghai"));
        assertTrue(output.contains("Jakarta"));
        assertTrue(output.contains("Karachi"));
        assertTrue(output.contains("Total cities displayed: 5"));
    }

    @Test
    void testDisplayReportDisplaysCorrectRankings() {
        String output = captureOutput(
                () -> feature13.displayReport(
                        validCities, TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains("1    Mumbai (Bombay)"));
        assertTrue(output.contains("2    Seoul"));
        assertTrue(output.contains("3    Shanghai"));
        assertTrue(output.contains("4    Jakarta"));
        assertTrue(output.contains("5    Karachi"));
    }

    @Test
    void testDisplayReportDisplaysPopulation() {
        String output = captureOutput(
                () -> feature13.displayReport(
                        validCities, TEST_CONTINENT, TEST_LIMIT
                )
        );

        assertTrue(output.contains("10,500,000"));
        assertTrue(output.contains("9,981,619"));
        assertTrue(output.contains("9,696,300"));
    }
}