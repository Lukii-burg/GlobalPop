
package com.globalpop.sprint2.world;

import com.globalpop.model.City;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Feature8IT {

    private static Feature8 feature8;

    @BeforeAll
    static void init() {
        feature8 = new Feature8();
    }

    @Test
    void testGetCitiesInContinent() throws SQLException {

        String continent = "Asia";

        List<City> cities =
                feature8.getCitiesInContinent(continent);

        assertNotNull(cities);
        assertFalse(cities.isEmpty());

        City topCity = cities.get(0);

        assertEquals(
                "Mumbai (Bombay)",
                topCity.getCityName(),
                "Top city in Asia should be Mumbai (Bombay)."
        );

        assertTrue(
                topCity.getPopulation() > 10_000_000,
                "Top city population should be over 10 million."
        );

        for (int i = 0; i < cities.size() - 1; i++) {

            assertTrue(
                    cities.get(i).getPopulation()
                            >= cities.get(i + 1).getPopulation(),
                    "Cities must be ordered from largest population to smallest."
            );
        }

        System.out.println(
                "Integration Test Passed: Successfully retrieved and sorted "
                        + cities.size() + " cities in " + continent + "!"
        );
    }

    @Test
    void testCaseInsensitiveContinentSearch() throws SQLException {

        List<City> cities =
                feature8.getCitiesInContinent("asia");

        assertNotNull(cities);
        assertFalse(cities.isEmpty());

        assertTrue(
                cities.stream().allMatch(
                        city -> city.getCountry() != null
                )
        );
    }

    @Test
    void testAllReturnedCitiesHaveRequiredDetails()
            throws SQLException {

        List<City> cities =
                feature8.getCitiesInContinent("Asia");

        assertNotNull(cities);
        assertFalse(cities.isEmpty());

        for (City city : cities) {

            assertNotNull(city);
            assertNotNull(city.getCityName());
            assertNotNull(city.getCountry());
            assertNotNull(city.getDistrict());
            assertTrue(
                    city.getPopulation() >= 0,
                    "City population must not be negative."
            );
        }
    }
}
