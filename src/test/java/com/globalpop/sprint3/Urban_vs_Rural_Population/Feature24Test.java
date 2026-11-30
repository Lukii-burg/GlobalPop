package com.globalpop.sprint3.Urban_vs_Rural_Population;

import com.globalpop.model.PopulationLivingInVsOutOfCities;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Feature24Test {

    @Test
    void testFeature24CanBeCreated() {
        Feature24 feature24 = new Feature24();

        assertNotNull(feature24);
    }

    @Test
    void testRegionPopulationPercentages() {
        PopulationLivingInVsOutOfCities report =
                new PopulationLivingInVsOutOfCities(
                        "Southeast Asia",
                        1000000L,
                        600000L,
                        400000L
                );

        assertEquals(60.0, report.getUrbanPercentage(), 0.001);
        assertEquals(40.0, report.getRuralPercentage(), 0.001);
    }

    @Test
    void testRegionPopulationTotalsAreConsistent() {
        PopulationLivingInVsOutOfCities report =
                new PopulationLivingInVsOutOfCities(
                        "Caribbean",
                        850000L,
                        500000L,
                        350000L
                );

        assertEquals(
                report.getTotalPopulation(),
                report.getUrbanPopulation() + report.getRuralPopulation()
        );
    }

    @Test
    void testZeroPopulationHasZeroPercentages() {
        PopulationLivingInVsOutOfCities report =
                new PopulationLivingInVsOutOfCities(
                        "Test Region",
                        0L,
                        0L,
                        0L
                );

        assertEquals(0.0, report.getUrbanPercentage(), 0.001);
        assertEquals(0.0, report.getRuralPercentage(), 0.001);
    }

    @Test
    void testGenerateAndDisplayReportWithEmptyResults() {
        Feature24 feature = new Feature24() {
            @Override
            public List<PopulationLivingInVsOutOfCities> getPopulationReports() {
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

        assertTrue(result.contains("Feature 24"));
        assertTrue(result.contains("No population data was found."));
    }

    @Test
    void testGenerateAndDisplayReportWithValidResults() {
        Feature24 feature = new Feature24() {
            @Override
            public List<PopulationLivingInVsOutOfCities> getPopulationReports() {
                return List.of(
                        new PopulationLivingInVsOutOfCities(
                                "Southeast Asia",
                                1000000L,
                                600000L,
                                400000L
                        ),
                        new PopulationLivingInVsOutOfCities(
                                "Caribbean",
                                850000L,
                                500000L,
                                350000L
                        )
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

        assertTrue(result.contains("Feature 24"));
        assertTrue(result.contains("Southeast Asia"));
        assertTrue(result.contains("Caribbean"));
        assertTrue(result.contains("Total regions displayed: 2"));
    }

    @Test
    void testGenerateAndDisplayReportHandlesSQLException() {
        Feature24 feature = new Feature24() {
            @Override
            public List<PopulationLivingInVsOutOfCities> getPopulationReports()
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

        assertTrue(result.contains("Error retrieving region population data"));
        assertTrue(result.contains("Test database error"));
    }

}