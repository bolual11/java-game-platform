// extracted observer as a pure abstract interface
package networking;
import java.io.IOException;
public interface Observer {
    void attach(String host, int port) throws IOException;
    void detach();
    void update(String message);
    void handleNotification(String message);
}
