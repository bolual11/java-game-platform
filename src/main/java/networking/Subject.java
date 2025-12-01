// extracted subject as a pure abstract interface
package networking;
public interface Subject {
    void attach(ObserverConnection observer);
    void detach(ObserverConnection observer);
    void notify(String message);
    void handleUpdate(ObserverConnection source, String message);
}
