import javax.swing.*;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gui.Go.GoGameGUI;
import gui.MainMenu;
import gui.Search;
import gui.chess.Chess;
import gui.myFrame;

public class Main {
    public static void main(String[] args) {
       // User user= new User("king", "123456", "king@gmail.com");
        UserDatabaseStub db = new UserDatabaseStub();
        AuthenticationManager auth = new AuthenticationManager(db);
        //auth.register("queen", "123456", "queen@gmail.com");

        // Search frame = new Search(db);
        // UserDatabaseStub db = new UserDatabaseStub();
        // AuthenticationManager auth = new AuthenticationManager(db);
        SwingUtilities.invokeLater(() -> new myFrame(auth, db));

        //JFrame menu = new MainMenu(auth, db, user);

        // Chess chess = new Chess();
        //JFrame frame = new GoGameGUI();
    }
}


