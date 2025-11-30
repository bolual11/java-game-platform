package networking;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.net.Socket;

public class SubjectConnection {
    private String host;
    private int port;
    private Socket subject;
    private PrintWriter out;
    private BufferedReader in;
    
    // Attach to Subject
    public void connect(String host, int port) throws IOException {
        this.host = host;
        this.port = port;

        this.subject = new Socket(this.host, this.port);
        this.out = new PrintWriter(subject.getOutputStream(), true);
        this.in  = new BufferedReader(new InputStreamReader(subject.getInputStream()));
    }

    // Update the Subject with a raw string
    public void sendUpdate(String message) {
        if (out != null) {
            out.println(message);
        } else {
            System.err.println("Not connected to subject.");
        }
    }

    // receive notification from Subject
    public String receiveNotify() throws IOException {
        if (in != null) {
            return in.readLine();
        } else {
            throw new IOException("Not connected to subject.");
        }
    }

    // detach simply by closing the socket
    public void close() throws IOException {
        if (subject != null) {
            subject.close();
        }
    }
}