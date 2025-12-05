package gui;

import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

public class LeaderboardPanelTest {

    @Test
    void testLeaderboardPanelBuilds() {
        LeaderboardPanel panel = new LeaderboardPanel();

        assertNotNull(panel);
        assertTrue(panel.getComponentCount() > 0);
    }
}
