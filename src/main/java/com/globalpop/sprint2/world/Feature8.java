
package com.globalpop.sprint2.world;

import com.globalpop.database.DatabaseConnection;
import com.globalpop.model.City;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Feature8 {

    private static final String DEFAULT_CONTINENT = "Asia";

    /**
     * Runs Feature 8 using the default continent.
     */
    public void run() throws SQLException {
        run(DEFAULT_CONTINENT);
    }

    /**
     * Queries and prints all cities in the specified continent.
     */
    public void run(String continent) throws SQLException {
        System.out.println(
                "\n--- Feature 8: All Cities in a Continent "
                        + "(Largest to Smallest Population) ---"
        );

        if (continent == null || continent.isBlank()) {
            System.out.println("Continent cannot be empty.");
            return;
        }

        List<City> cities = getCitiesInContinent(continent.trim());
        displayReport(cities, continent.trim());
    }

    /**
     * Retrieves all cities in a continent, ordered by population.
     */
    public List<City> getCitiesInContinent(String continent)
            throws SQLException {

        if (continent == null || continent.isBlank()) {
            throw new IllegalArgumentException(
                    "Continent cannot be empty."
            );
        }

        List<City> cities = new ArrayList<>();

        String query =
                "SELECT ci.Name AS CityName, co.Name AS CountryName, "
                        + "ci.District, ci.Population "
                        + "FROM city ci "
                        + "JOIN country co ON ci.CountryCode = co.Code "
                        + "WHERE LOWER(co.Continent) = LOWER(?) "
                        + "ORDER BY ci.Population DESC, ci.Name ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, continent.trim());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    City city = new City(
                            rs.getString("CityName"),
                            rs.getString("CountryName"),
                            rs.getString("District"),
                            rs.getInt("Population")
                    );

                    cities.add(city);
                }
            }
        }

        return cities;
    }

    /**
     * Displays the continent city report.
     */
    public void displayReport(List<City> cities, String continent) {

        if (cities == null || cities.isEmpty()) {
            System.out.println(
                    "\nNo cities found for continent: \""
                            + continent + "\""
            );
            return;
        }

        System.out.println(
                "\n=========================================================================================="
        );

        System.out.printf(
                "Report 8: CITIES IN CONTINENT: %s "
                        + "(LARGEST TO SMALLEST POPULATION)%n",
                continent != null ? continent.toUpperCase(Locale.ROOT) : "N/A"
        );

        System.out.println(
                "=========================================================================================="
        );

        System.out.printf(
                "%-25s | %-25s | %-20s | %-15s%n",
                "City",
                "Country",
                "District",
                "Population"
        );

        System.out.println(
                "------------------------------------------------------------------------------------------"
        );

        for (City city : cities) {
            if (city == null) {
                continue;
            }

            System.out.printf(
                    "%-25s | %-25s | %-20s | %,15d%n",
                    city.getCityName(),
                    city.getCountry(),
                    city.getDistrict(),
                    city.getPopulation()
            );
        }

        System.out.println(
                "==========================================================================================\n"
        );
    }
}
