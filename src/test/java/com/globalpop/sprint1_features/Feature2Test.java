
package com.globalpop.sprint1_features;

import com.globalpop.model.Country;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Feature2Test {

    private Feature2 feature2;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    private List<Country> validCountries;

    @BeforeEach
    void setUp() {
        feature2 = new Feature2();

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(
                output,
                true,
                StandardCharsets.UTF_8
        ));

        validCountries = new ArrayList<>(List.of(
                new Country(
                        "CHN", "China", "Asia",
                        "Eastern Asia", 1400000000L, "Beijing"
                ),
                new Country(
                        "IND", "India", "Asia",
                        "Southern Asia", 1380000000L, "New Delhi"
                ),
                new Country(
                        "IDN", "Indonesia", "Asia",
                        "Southeast Asia", 273000000L, "Jakarta"
                )
        ));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    private String getOutput() {
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("Should reject null continent")
    void testNullContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature2.getCountriesByContinent(null)
        );
    }

    @Test
    @DisplayName("Should reject empty continent")
    void testEmptyContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature2.getCountriesByContinent("")
        );
    }

    @Test
    @DisplayName("Should reject blank continent")
    void testBlankContinent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> feature2.getCountriesByContinent("   ")
        );
    }

    @Test
    @DisplayName("Should display a valid country report")
    void testDisplayReportWithValidCountries() {

        feature2.displayReport("Asia", validCountries);

        String report = getOutput();

        assertTrue(report.contains("REPORT 2: ALL COUNTRIES IN ASIA"));
        assertTrue(report.contains("ORDERED BY POPULATION"));
        assertTrue(report.contains("CHN"));
        assertTrue(report.contains("China"));
        assertTrue(report.contains("Beijing"));
        assertTrue(report.contains("IND"));
        assertTrue(report.contains("India"));
        assertTrue(report.contains("Total Countries: 3"));
        assertTrue(report.contains("Feature 2 completed."));
    }

    @Test
    @DisplayName("Should handle a null country list")
    void testDisplayReportWithNullList() {

        feature2.displayReport("Asia", null);

        String report = getOutput();

        assertTrue(report.contains(
                "No countries found for continent: Asia"
        ));
        assertTrue(report.contains("Total Countries: 0"));
        assertTrue(report.contains("Feature 2 completed."));
    }

    @Test
    @DisplayName("Should handle an empty country list")
    void testDisplayReportWithEmptyList() {

        feature2.displayReport("Asia", new ArrayList<>());

        String report = getOutput();

        assertTrue(report.contains(
                "No countries found for continent: Asia"
        ));
        assertTrue(report.contains("Total Countries: 0"));
    }

    @Test
    @DisplayName("Should skip null country elements")
    void testDisplayReportWithNullCountry() {

        List<Country> countriesWithNull =
                new ArrayList<>(validCountries);

        countriesWithNull.add(null);

        feature2.displayReport("Asia", countriesWithNull);

        String report = getOutput();

        assertTrue(report.contains("China"));
        assertTrue(report.contains("India"));
        assertTrue(report.contains("Countries displayed: 3"));
        assertFalse(report.contains("null |"));
    }

    @Test
    @DisplayName("Should display N/A when capital is null")
    void testDisplayReportWithNullCapital() {

        List<Country> countries = List.of(
                new Country(
                        "MMR", "Myanmar", "Asia",
                        "Southeast Asia", 54409800L, null
                )
        );

        feature2.displayReport("Asia", countries);

        assertTrue(getOutput().contains("N/A"));
        assertTrue(getOutput().contains("Myanmar"));
    }

    @Test
    @DisplayName("Should display N/A when capital is blank")
    void testDisplayReportWithBlankCapital() {

        List<Country> countries = List.of(
                new Country(
                        "MMR", "Myanmar", "Asia",
                        "Southeast Asia", 54409800L, "   "
                )
        );

        feature2.displayReport("Asia", countries);

        assertTrue(getOutput().contains("N/A"));
    }

    @Test
    @DisplayName("Should handle a null continent in report heading")
    void testDisplayReportWithNullContinent() {

        feature2.displayReport(null, validCountries);

        assertTrue(getOutput().contains("REPORT 2: ALL COUNTRIES IN N/A"));
    }
}
