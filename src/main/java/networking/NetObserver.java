package networking;
import java.io.*;

public class NetObserver implements Observer {

    private SubjectConnection subject;

    // Attach to Subject
    @Override
    public void attach(String host, int port) throws IOException {
        subject = new SubjectConnection();
        subject.connect(host, port);

        Thread listener = new Thread(this::listenLoop);
        listener.setDaemon(true);
        listener.start();
    }

        // Detach simply by closing the socket
    @Override
    public void detach() {
        try {
            if (subject != null) subject.close();
        } catch (IOException ignored) {}
    }

    // Update the Subject with a raw string
    @Override
    public void update(String message) {
        if (subject != null) {
            subject.sendUpdate(message);
        }
    }

    private void listenLoop() {
        try {
            String line;
            while ((line = subject.receiveNotify()) != null) {
                handleNotification(line);
            }
        } catch (IOException e) {
            System.out.println("Disconnected from subject: " + e.getMessage());
        }
    }

    // Notification handler for raw string
    @Override
    public void handleNotification(String message) {
        System.out.println("Observer received: " + message);
    }
}
