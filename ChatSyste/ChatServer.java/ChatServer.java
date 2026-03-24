import java.util.ArrayList;

import java.net.*;
import java.io.*;

public class ChatServer {
    ArrayList<OutputStream> arrayList = new ArrayList<>();
    static ServerSocket universalSocket = null;
    static ArrayList<ConnectionHandler> handlers = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        try {
            universalSocket = new ServerSocket(8080);
            ConnectionHandler newConnection = new ConnectionHandler(universalSocket, handlers);
            newConnection.start();
            handlers.add(newConnection);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}

class ConnectionHandler extends Thread {
    ObjectInputStream clientOutput;
    ObjectOutputStream clientInput;

    ServerSocket requestedServer;
    Socket clientReception;
    ArrayList<ConnectionHandler> handlers;

    public ConnectionHandler(ServerSocket newSock, ArrayList<ConnectionHandler> handlers) throws IOException {
        requestedServer = newSock;
        clientReception = requestedServer.accept();
        clientOutput = new ObjectInputStream(clientReception.getInputStream());
        clientInput = new ObjectOutputStream(clientReception.getOutputStream());
    }

    public void messagingService() throws IOException {
        while (true) {
            try {
                System.out.println("trying 2 read");
                String result = (String) clientOutput.readObject();
                System.out.println(result);
                for (int i = 0; i < handlers.size(); i++) {
                    ConnectionHandler otherHandler = handlers.get(i);
                    try {
                        otherHandler.clientInput.writeObject(result);
                    } catch (Exception e) {
                        // TODO: handle exception
                    }
                }
               // messagingService();
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }

    public synchronized void run() {
        try {
            messagingService();
        } catch (Exception e) {
            e.printStackTrace();
            // TODO: handle exception
        }

    }
}