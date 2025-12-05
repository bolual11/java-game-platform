package gui;

import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

public class ViewProfileTest {

    @Test
    void testViewProfileLoadsUserData() {
        // use the constructor that actually exists: (String username, String email)
        JFrame view = new ViewProfile("tester", "tester@mail.com");

        assertNotNull(view);
        assertEquals("My Profile", view.getTitle());
    }
}
