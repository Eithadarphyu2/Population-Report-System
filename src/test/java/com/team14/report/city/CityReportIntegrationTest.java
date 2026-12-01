package com.team14.report.city;

import com.team14.report.ReportOutput;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import static com.team14.report.ReportAssertions.assertWellFormed;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests for the city reports (requirements 7 to 16).
 * <p>
 * Each test runs a report against the real MySQL "world" database (needs the
 * MySQL container) and checks what is printed. The expected numbers come from
 * database/world.sql: 4,079 cities, 841 in Europe, 156 in Southern Europe,
 * 81 in the United Kingdom and 71 in the district England.
 */
class CityReportIntegrationTest {

    private static final List<String> HEADINGS =
            List.of("Name", "Country", "District", "Population");

    // helpers

    private static ReportOutput run(CityReport report) throws SQLException {
        return ReportOutput.capture(report);
    }

    private static void assertAllRowsHave(ReportOutput output, String heading, String expected) {
        assertTrue(output.column(heading).stream().allMatch(expected::equals),
                "Every row should have " + heading + " = " + expected);
    }

    // all cities in the world

    @Test
    @DisplayName("All cities: report output is well-formed")
    void allCitiesInWorldIsWellFormed() throws SQLException {

        ReportOutput output = run(new AllCitiesInWorldReport());

        assertWellFormed(output, "All Cities in the World by Population", HEADINGS);
    }

    @Test
    @DisplayName("All cities: every city in the world is listed")
    void allCitiesInWorldCount() throws SQLException {

        ReportOutput output = run(new AllCitiesInWorldReport());

        assertEquals(4079, output.totalRecords(),
                "World database should contain 4,079 cities");
    }

    @Test
    @DisplayName("All cities: first row shows Mumbai (Bombay)")
    void allCitiesFirstRowName() throws SQLException {

        Map<String, String> first = run(new AllCitiesInWorldReport()).firstRow();

        assertEquals("Mumbai (Bombay)", first.get("Name"),
                "Most populated city should be Mumbai (Bombay)");
    }

    @Test
    @DisplayName("All cities: first row shows India as country")
    void allCitiesFirstRowCountry() throws SQLException {

        Map<String, String> first = run(new AllCitiesInWorldReport()).firstRow();

        assertEquals("India", first.get("Country"),
                "Country of Mumbai (Bombay) should be India");
    }

    @Test
    @DisplayName("All cities: first row shows Maharashtra as district")
    void allCitiesFirstRowDistrict() throws SQLException {

        Map<String, String> first = run(new AllCitiesInWorldReport()).firstRow();

        assertEquals("Maharashtra", first.get("District"),
                "District of Mumbai (Bombay) should be Maharashtra");
    }

    @Test
    @DisplayName("All cities: first row shows formatted population")
    void allCitiesFirstRowPopulation() throws SQLException {

        Map<String, String> first = run(new AllCitiesInWorldReport()).firstRow();

        assertEquals("10,500,000", first.get("Population"),
                "Population of Mumbai (Bombay) should be 10,500,000");
    }

    @Test
    @DisplayName("All cities: Ciudad Losada is in Venezuela")
    void allCitiesMissingDistrictCountry() throws SQLException {

        Map<String, String> city =
                run(new AllCitiesInWorldReport()).rowWhere("Name", "Ciudad Losada");

        assertEquals("Venezuela", city.get("Country"),
                "Ciudad Losada should be in Venezuela");
    }

    @Test
    @DisplayName("All cities: a city with no district shows 'No district recorded'")
    void allCitiesShowsMissingDistrict() throws SQLException {

        Map<String, String> city =
                run(new AllCitiesInWorldReport()).rowWhere("Name", "Ciudad Losada");

        assertEquals("No district recorded", city.get("District"),
                "Missing district should display 'No district recorded'");
    }

    // cities in a continent

    @Test
    @DisplayName("Cities by continent: report output is well-formed")
    void citiesByContinentIsWellFormed() throws SQLException {

        ReportOutput output = run(new CitiesByContinentReport("Europe"));

        assertWellFormed(output, "Cities in Europe by Population", HEADINGS);
    }

    @Test
    @DisplayName("Cities by continent: every city of that continent is listed")
    void citiesByContinentCount() throws SQLException {

        ReportOutput output = run(new CitiesByContinentReport("Europe"));

        assertEquals(841, output.totalRecords(),
                "Europe should have 841 cities");
    }

    @Test
    @DisplayName("Cities by continent: first city in Europe is Moscow")
    void citiesByContinentFirstCityName() throws SQLException {

        ReportOutput output = run(new CitiesByContinentReport("Europe"));

        assertEquals("Moscow", output.firstRow().get("Name"),
                "Most populated city in Europe should be Moscow");
    }

    @Test
    @DisplayName("Cities by continent: Moscow population matches expected value")
    void citiesByContinentFirstCityPopulation() throws SQLException {

        ReportOutput output = run(new CitiesByContinentReport("Europe"));

        assertEquals("8,389,200", output.firstRow().get("Population"),
                "Population of Moscow should be 8,389,200");
    }

    @Test
    @DisplayName("Cities by continent: an unknown continent gives an empty report")
    void citiesByUnknownContinent() throws SQLException {

        assertEquals(0, run(new CitiesByContinentReport("Atlantis")).totalRecords(),
                "Unknown continent should return 0 cities");
    }

    @Test
    @DisplayName("Cities by continent: SQL in the input is treated as plain text")
    void citiesByContinentIsNotOpenToSqlInjection() throws SQLException {

        assertEquals(0, run(new CitiesByContinentReport("Europe' OR '1'='1")).totalRecords(),
                "SQL injection input should return 0 cities");
    }

    // cities in a region

    @Test
    @DisplayName("Cities by region: report output is well-formed")
    void citiesByRegionIsWellFormed() throws SQLException {

        ReportOutput output = run(new CitiesByRegionReport("Southern Europe"));

        assertWellFormed(output, "Cities in Southern Europe by Population", HEADINGS);
    }

    @Test
    @DisplayName("Cities by region: every city of that region is listed")
    void citiesByRegionCount() throws SQLException {

        ReportOutput output = run(new CitiesByRegionReport("Southern Europe"));

        assertEquals(156, output.totalRecords(),
                "Southern Europe should have 156 cities");
    }

    @Test
    @DisplayName("Cities by region: first city in Southern Europe is Madrid")
    void citiesByRegionFirstCityName() throws SQLException {

        ReportOutput output = run(new CitiesByRegionReport("Southern Europe"));

        assertEquals("Madrid", output.firstRow().get("Name"),
                "Most populated city in Southern Europe should be Madrid");
    }

    @Test
    @DisplayName("Cities by region: Madrid population matches expected value")
    void citiesByRegionFirstCityPopulation() throws SQLException {

        ReportOutput output = run(new CitiesByRegionReport("Southern Europe"));

        assertEquals("2,879,052", output.firstRow().get("Population"),
                "Population of Madrid should be 2,879,052");
    }

    // cities in a country

    @Test
    @DisplayName("Cities by country: report output is well-formed")
    void citiesByCountryIsWellFormed() throws SQLException {

        ReportOutput output = run(new CitiesByCountryReport("United Kingdom"));

        assertWellFormed(output, "Cities in United Kingdom by Population", HEADINGS);
    }

    @Test
    @DisplayName("Cities by country: expected number of cities is listed")
    void citiesByCountryCount() throws SQLException {

        ReportOutput output = run(new CitiesByCountryReport("United Kingdom"));

        assertEquals(81, output.totalRecords(),
                "United Kingdom should have 81 cities");
    }

    @Test
    @DisplayName("Cities by country: only cities of that country are listed")
    void citiesByCountryAllRowsMatchCountry() throws SQLException {

        ReportOutput output = run(new CitiesByCountryReport("United Kingdom"));

        assertAllRowsHave(output, "Country", "United Kingdom");
    }

    @Test
    @DisplayName("Cities by country: most populated city in UK is London")
    void citiesByCountryFirstCity() throws SQLException {

        ReportOutput output = run(new CitiesByCountryReport("United Kingdom"));

        assertEquals("London", output.firstRow().get("Name"),
                "Most populated city in the United Kingdom should be London");
    }

    @Test
    @DisplayName("Cities by country: country code gives same record count as name")
    void citiesByCountryCodeRecordCount() throws SQLException {

        ReportOutput byCode = run(new CitiesByCountryReport("GBR"));
        ReportOutput byName = run(new CitiesByCountryReport("United Kingdom"));

        assertEquals(byName.totalRecords(), byCode.totalRecords(),
                "Country code GBR should return the same record count as United Kingdom");
    }

    @Test
    @DisplayName("Cities by country: country code gives same populations as name")
    void citiesByCountryCodePopulations() throws SQLException {

        ReportOutput byCode = run(new CitiesByCountryReport("GBR"));
        ReportOutput byName = run(new CitiesByCountryReport("United Kingdom"));

        assertEquals(byName.populations(), byCode.populations(),
                "Country code GBR should return the same populations as United Kingdom");
    }

    @Test
    @DisplayName("Cities by country: an unknown country gives an empty report")
    void citiesByUnknownCountry() throws SQLException {

        assertEquals(0, run(new CitiesByCountryReport("Narnia")).totalRecords(),
                "Unknown country should return 0 cities");
    }

    // cities in a district

    @Test
    @DisplayName("Cities by district: report output is well-formed")
    void citiesByDistrictIsWellFormed() throws SQLException {

        ReportOutput output = run(new CitiesByDistrictReport("England"));

        assertWellFormed(output, "Cities in England District by Population", HEADINGS);
    }

    @Test
    @DisplayName("Cities by district: expected number of cities is listed")
    void citiesByDistrictCount() throws SQLException {

        ReportOutput output = run(new CitiesByDistrictReport("England"));

        assertEquals(71, output.totalRecords(),
                "England district should have 71 cities");
    }

    @Test
    @DisplayName("Cities by district: all rows have England as district")
    void citiesByDistrictAllRowsMatchDistrict() throws SQLException {

        ReportOutput output = run(new CitiesByDistrictReport("England"));

        assertAllRowsHave(output, "District", "England");
    }

    @Test
    @DisplayName("Cities by district: all rows have United Kingdom as country")
    void citiesByDistrictAllRowsMatchCountry() throws SQLException {

        ReportOutput output = run(new CitiesByDistrictReport("England"));

        assertAllRowsHave(output, "Country", "United Kingdom");
    }

    @Test
    @DisplayName("Cities by district: most populated city in England is London")
    void citiesByDistrictFirstCity() throws SQLException {

        ReportOutput output = run(new CitiesByDistrictReport("England"));

        assertEquals("London", output.firstRow().get("Name"),
                "Most populated city in England should be London");
    }

    @Test
    @DisplayName("Cities by district: spaces around the district are ignored")
    void citiesByDistrictTrimsInput() throws SQLException {

        assertEquals(71, run(new CitiesByDistrictReport("  England ")).totalRecords(),
                "Surrounding spaces around the district name should be trimmed");
    }

    @Test
    @DisplayName("Cities by district: an unknown district gives an empty report")
    void citiesByUnknownDistrict() throws SQLException {

        assertEquals(0, run(new CitiesByDistrictReport("Mordor")).totalRecords(),
                "Unknown district should return 0 cities");
    }

    // top N cities in the world

    @Test
    @DisplayName("Top N cities worldwide: report output is well-formed")
    void topCitiesWorldwideIsWellFormed() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertWellFormed(output, "Top 5 Populated Cities Worldwide", HEADINGS);
    }

    @Test
    @DisplayName("Top N cities worldwide: returns N records")
    void topCitiesWorldwideCount() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals(5, output.totalRecords(),
                "Top 5 cities worldwide should return 5 records");
    }

    @Test
    @DisplayName("Top N cities worldwide: top 5 populations match expected values")
    void topCitiesWorldwidePopulations() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals(
                List.of(10_500_000L, 9_981_619L, 9_968_485L, 9_696_300L, 9_604_900L),
                output.populations(),
                "Top 5 worldwide city populations should match expected values"
        );
    }

    @Test
    @DisplayName("Top N cities worldwide: 1st city is Mumbai (Bombay)")
    void topCitiesWorldwideFirstName() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals("Mumbai (Bombay)", output.rows().get(0).get("Name"),
                "1st most populated city should be Mumbai (Bombay)");
    }

    @Test
    @DisplayName("Top N cities worldwide: 2nd city is Seoul")
    void topCitiesWorldwideSecondName() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals("Seoul", output.rows().get(1).get("Name"),
                "2nd most populated city should be Seoul");
    }

    @Test
    @DisplayName("Top N cities worldwide: 4th city is Shanghai")
    void topCitiesWorldwideFourthName() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals("Shanghai", output.rows().get(3).get("Name"),
                "4th most populated city should be Shanghai");
    }

    @Test
    @DisplayName("Top N cities worldwide: 5th city is Jakarta")
    void topCitiesWorldwideFifthName() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(5));

        assertEquals("Jakarta", output.rows().get(4).get("Name"),
                "5th most populated city should be Jakarta");
    }

    @Test
    @DisplayName("Top N cities worldwide: N = 1 returns 1 record")
    void topCitiesWorldwideOneCount() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(1));

        assertEquals(1, output.totalRecords(),
                "Top 1 city worldwide should return 1 record");
    }

    @Test
    @DisplayName("Top N cities worldwide: N = 1 gives only the largest city")
    void topCitiesWorldwideOneName() throws SQLException {

        ReportOutput output = run(new TopCitiesByWorldwideReport(1));

        assertEquals("Mumbai (Bombay)", output.firstRow().get("Name"),
                "Top 1 city worldwide should be Mumbai (Bombay)");
    }

    // top N cities in a continent

    @Test
    @DisplayName("Top N cities in a continent: report output is well-formed")
    void topCitiesByContinentIsWellFormed() throws SQLException {

        ReportOutput output = run(new TopCitiesByContinentReport("Europe", 3));

        assertWellFormed(output, "Top 3 Populated Cities in Europe", HEADINGS);
    }

    @Test
    @DisplayName("Top N cities in a continent: the N largest cities of that continent")
    void topCitiesByContinentNames() throws SQLException {

        ReportOutput output = run(new TopCitiesByContinentReport("Europe", 3));

        assertEquals(List.of("Moscow", "London", "St Petersburg"), output.column("Name"),
                "Top 3 cities in Europe should be Moscow, London, and St Petersburg");
    }

    // top N cities in a region

    @Test
    @DisplayName("Top N cities in a region: report output is well-formed")
    void topCitiesByRegionIsWellFormed() throws SQLException {

        ReportOutput output = run(new TopCitiesByRegionReport("Southern Europe", 3));

        assertWellFormed(output, "Top 3 Populated Cities in Southern Europe", HEADINGS);
    }

    @Test
    @DisplayName("Top N cities in a region: the N largest cities of that region")
    void topCitiesByRegionNames() throws SQLException {

        ReportOutput output = run(new TopCitiesByRegionReport("Southern Europe", 3));

        assertEquals(List.of("Madrid", "Roma", "Barcelona"), output.column("Name"),
                "Top 3 cities in Southern Europe should be Madrid, Roma, and Barcelona");
    }

    // top N cities in a country

    @Test
    @DisplayName("Top N cities in a country: report output is well-formed")
    void topCitiesByCountryIsWellFormed() throws SQLException {

        ReportOutput output = run(new TopCitiesByCountryReport("United Kingdom", 5));

        assertWellFormed(output, "Top 5 Populated Cities in United Kingdom", HEADINGS);
    }

    @Test
    @DisplayName("Top N cities in a country: all rows belong to the country")
    void topCitiesByCountryMatchesCountry() throws SQLException {

        ReportOutput output = run(new TopCitiesByCountryReport("United Kingdom", 5));

        assertAllRowsHave(output, "Country", "United Kingdom");
    }

    @Test
    @DisplayName("Top N cities in a country: the N largest cities of that country")
    void topCitiesByCountryNames() throws SQLException {

        ReportOutput output = run(new TopCitiesByCountryReport("United Kingdom", 5));

        assertEquals(
                List.of("London", "Birmingham", "Glasgow", "Liverpool", "Edinburgh"),
                output.column("Name"),
                "Top 5 cities in the United Kingdom should match expected order"
        );
    }

    // top N cities in a district

    @Test
    @DisplayName("Top N cities in a district: report output is well-formed")
    void topCitiesByDistrictIsWellFormed() throws SQLException {

        ReportOutput output = run(new TopCitiesByDistrictReport("England", 3));

        assertWellFormed(output, "Top 3 Populated Cities in England", HEADINGS);
    }

    @Test
    @DisplayName("Top N cities in a district: all rows belong to the district")
    void topCitiesByDistrictMatchesDistrict() throws SQLException {

        ReportOutput output = run(new TopCitiesByDistrictReport("England", 3));

        assertAllRowsHave(output, "District", "England");
    }

    @Test
    @DisplayName("Top N cities in a district: the N largest cities of that district")
    void topCitiesByDistrictNames() throws SQLException {

        ReportOutput output = run(new TopCitiesByDistrictReport("England", 3));

        assertEquals(List.of("London", "Birmingham", "Liverpool"), output.column("Name"),
                "Top 3 cities in England should be London, Birmingham, and Liverpool");
    }

    @Test
    @DisplayName("Top N cities in a district: N larger than the district gives all of it")
    void topCitiesByDistrictMoreThanExist() throws SQLException {

        assertEquals(71, run(new TopCitiesByDistrictReport("England", 500)).totalRecords(),
                "Requesting more cities than exist in England should return all 71 cities");
    }
}