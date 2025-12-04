import javax.swing.*;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gui.MainMenu;
import gui.chess.Chess;
import gui.myFrame;

public class Main {
    public static void main(String[] args) {
        UserDatabaseStub db = new UserDatabaseStub();
        AuthenticationManager auth = new AuthenticationManager(db);
        SwingUtilities.invokeLater(() -> new myFrame(auth, db));
       // UserDatabaseStub db = new UserDatabaseStub();
        //AuthenticationManager auth = new AuthenticationManager(db);
       // User user= new User("king", "123456", "king@gmail.com");
       // JFrame menu = new MainMenu(auth, db, user);

       //Chess chess = new Chess();
    }
}
