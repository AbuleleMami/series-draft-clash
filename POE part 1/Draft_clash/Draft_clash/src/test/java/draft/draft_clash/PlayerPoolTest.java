package draft.draft_clash;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class PlayerPoolTest {

    private PlayerPool playerPool;

    @Before
    public void setUp() {
        playerPool = new PlayerPool(); // Loads from src/main/resources/players.json
    }

    @Test
    public void testJsonLoading() {
        List<Player> players = playerPool.getPlayers();
        assertNotNull("Player list should not be null", players);
        assertFalse("Player list should not be empty after JSON load", players.isEmpty());
        assertTrue("Should load at least some players from JSON", players.size() >= 3); // Adjust based on test JSON
    }

    @Test
    public void testGetRandomOptions() {
        List<Player> options = playerPool.getRandomOptions("Forward", 5);
        assertNotNull("Options list should not be null", options);
        assertTrue("Should return at most 5 options", options.size() <= 5);
        for (Player p : options) {
            assertEquals("All players should match the requested position", "Forward", p.getPosition());
        }
    }

    @Test
    public void testGetOptionsString() {
        List<Player> samplePlayers = List.of(
            new Forward("Test Player 1", 85, "Test", "Test League", 83),
            new Forward("Test Player 2", 87, "Test", "Test League", 85)
        );
        String result = playerPool.getOptionsString(samplePlayers);
        assertTrue("Should include player 1", result.contains("1: Test Player 1"));
        assertTrue("Should include player 2", result.contains("2: Test Player 2"));
    }
}