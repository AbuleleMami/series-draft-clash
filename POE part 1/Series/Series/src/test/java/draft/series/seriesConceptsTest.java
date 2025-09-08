package draft.series;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class seriesConceptsTest {

    @Before
    public void setUp() {
        // Reset the array and count before each test
        seriesConcepts.seriesCount = 0;
        for (int i = 0; i < seriesConcepts.seriesArray.length; i++) {
            seriesConcepts.seriesArray[i] = null;
        }

        // Add a test series entry
        seriesConcepts.seriesArray[0] = new seriesModel("101", "Extreme Sports", "12", "10");
        seriesConcepts.seriesCount = 1;
    }

    @Test
    public void testSearchSeries_Found() {
        int index = seriesConcepts.findSeriesIndexById("101");
        assertTrue(index >= 0);
        assertEquals("Extreme Sports", seriesConcepts.seriesArray[index].seriesName);
    }

    @Test
    public void testSearchSeries_NotFound() {
        int index = seriesConcepts.findSeriesIndexById("999");
        assertEquals(-1, index);
    }

    @Test
    public void testUpdateSeries() {
        int index = seriesConcepts.findSeriesIndexById("101");
        assertTrue(index >= 0);

        seriesConcepts.seriesArray[index].seriesName = "Updated Name";
        seriesConcepts.seriesArray[index].seriesAge = "10";
        seriesConcepts.seriesArray[index].numberOfEpisodes = "15";

        assertEquals("Updated Name", seriesConcepts.seriesArray[index].seriesName);
        assertEquals("10", seriesConcepts.seriesArray[index].seriesAge);
        assertEquals("15", seriesConcepts.seriesArray[index].numberOfEpisodes);
    }

    @Test
    public void testDeleteSeries_Found() {
        int index = seriesConcepts.findSeriesIndexById("101");
        assertTrue(index >= 0);

        // Simulate deletion
        for (int i = index; i < seriesConcepts.seriesCount - 1; i++) {
            seriesConcepts.seriesArray[i] = seriesConcepts.seriesArray[i + 1];
        }
        seriesConcepts.seriesArray[--seriesConcepts.seriesCount] = null;

        assertEquals(-1, seriesConcepts.findSeriesIndexById("101"));
        assertEquals(0, seriesConcepts.seriesCount);
    }

    @Test
    public void testDeleteSeries_NotFound() {
        int index = seriesConcepts.findSeriesIndexById("999");
        assertEquals(-1, index);
        assertEquals(1, seriesConcepts.seriesCount); // Still only 1 item in array
    }

    @Test
    public void testSeriesAgeRestriction_Valid() {
        assertTrue(seriesConcepts.isValidAge("10"));
        assertTrue(seriesConcepts.isValidAge("2"));
        assertTrue(seriesConcepts.isValidAge("18"));
    }

    @Test
    public void testSeriesAgeRestriction_Invalid() {
        assertFalse(seriesConcepts.isValidAge("20"));  // Too high
        assertFalse(seriesConcepts.isValidAge("1"));   // Too low
        assertFalse(seriesConcepts.isValidAge("-1"));  // Negative
        assertFalse(seriesConcepts.isValidAge("Ten")); // Not a number
    }
}
