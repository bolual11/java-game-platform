package gui;

import gameplatform.profile_and_authentication.*;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

public class MainMenuTest {

    @Test
    void testMainMenuCreation() {
        UserDatabaseStub db = new UserDatabaseStub();
        AuthenticationManager auth = new AuthenticationManager(db);

        User user = new User("testUser", "password", "email@mail.com");
        db.saveUser(user);

        JFrame menu = new MainMenu(auth, db, user);

        assertNotNull(menu);
        assertEquals("Main Menu", menu.getTitle());
    }
}
