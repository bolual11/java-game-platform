import javax.swing.*;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gui.MainMenu;
import gui.myFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new myFrame());

    }
}
