package networking;
import java.io.*;
import java.net.*;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class NetSubject implements Subject {

    private final int port;
    private final List<ObserverConnection> observers = new CopyOnWriteArrayList<>();

    // Represent one incoming message, keeping track of source observer
    private static class IncomingMessage {
        final ObserverConnection source;
        final String payload;

        IncomingMessage(ObserverConnection source, String payload) {
            this.source = source;
            this.payload = payload;
        }
    }

    private final BlockingQueue<IncomingMessage> messageQueue = new LinkedBlockingQueue<>();

    public NetSubject(int port) {
        this.port = port;
    }

    @Override
    public void attach(ObserverConnection observer) {
        observers.add(observer);
    }

    @Override
    public void detach(ObserverConnection observer) {
        observers.remove(observer);
        observer.close();
    }

    @Override
    public void notify(String message) {
        // send message to all observers
        for (ObserverConnection o : observers) {
            o.sendNotify(message);
        }
    }

    @Override
    public void handleUpdate(ObserverConnection source, String message) {
        System.out.println("Handling update from observer: " + source + " " + message);
        notify(message);
    }

    // number of observers
    public int numObservers() {
        return observers.size();
    }

    // Enqueue incoming message from observer
    private void enqueueMessage(ObserverConnection source, String payload) {
        messageQueue.offer(new IncomingMessage(source, payload));
    }

    // Dispatcher thread: reads from queue, calls handleUpdate()
    private void startDispatcherThread() {
        Thread dispatcher = new Thread(() -> {
            try {
                while (true) {
                    IncomingMessage msg = messageQueue.poll(5, TimeUnit.SECONDS);

                    if (msg != null) {
                        handleUpdate(msg.source, msg.payload);
                    } else {
                        // timeout, can do periodic tasks here if needed
                        handleUpdate(null, "Keep-alive");
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Dispatcher interrupted, exiting.");
            }
        });
        dispatcher.setDaemon(true);
        dispatcher.start();
    }

    // One observer handler: just reads lines, enqueues them
    private void handleObserver(Socket socket) {
        ObserverConnection obs = null;
        try {
            obs = new ObserverConnection(socket);
            attach(obs);

            System.out.println("New observer " + obs + " connected from " + socket.getRemoteSocketAddress());

            BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String line;
            while ((line = in.readLine()) != null) {
                enqueueMessage(obs, line);
            }

            System.out.println("Observer " + obs + " disconnected normally.");
        } catch (IOException e) {
            System.out.println("Observer connection error: " + e.getMessage());
        } finally {
            if (obs != null) {
                detach(obs);
            } else {
                try { socket.close(); } catch (IOException ignored) {}
            }
        }
    }

    public void start() throws IOException {
        startDispatcherThread();

        @SuppressWarnings("resource")
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Subject server listening on port " + port);

        while (true) {
            Socket client = serverSocket.accept();
            Thread t = new Thread(() -> handleObserver(client));
            t.start();
        }
    }
}
