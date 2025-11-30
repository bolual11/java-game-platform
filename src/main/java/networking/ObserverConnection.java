// Small wrapper for each observer connection.  Since the
// Subject and Observer are on different machines, we need to
// send messages over a socket connection and have to adapt
// the class diagram accordingly.
package networking;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class ObserverConnection {
    private final Socket socket;
    private final PrintWriter out;

    public ObserverConnection(Socket socket) throws IOException {
        this.socket = socket;
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void sendNotify(String message) {
        out.println(message);
    }

    public void close() {
        try {
            socket.close();
        } catch (IOException ignored) {}
    }
}
