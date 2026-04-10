import java.util.ArrayList;

import java.net.*;
import java.io.*;

public class ChatServer {

    public static ServerSocket universalSocket = null;
    public static ArrayList<ConnectionHandler> handlers = new ArrayList<>();

    public static void handleConnections() throws IOException {
        Socket clientSocket = universalSocket.accept();
        System.out.println("new connection created");
        ConnectionHandler newConnection = new ConnectionHandler(clientSocket, handlers);
        newConnection.start();
        handlers.add(newConnection);
        handleConnections();
    }

    public static void main(String[] args) throws IOException {
        try {
            universalSocket = new ServerSocket(8080);
            handleConnections();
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

    public ConnectionHandler(Socket clientReception, ArrayList<ConnectionHandler> handlers) throws IOException {
        this.handlers = handlers;
        this.clientReception = clientReception;
        clientInput = new ObjectOutputStream(clientReception.getOutputStream());
        clientInput.flush();
        clientOutput = new ObjectInputStream(clientReception.getInputStream());
    }

    // postcondition: clientOutput and clientInput both defined
    // 
    public void messagingService() throws IOException {
        while (true & clientReception.isConnected()) {
            try {
                String result = (String) clientOutput.readObject();
                if (result.equals("disconnect")) {
                    break;

                }

                System.out.println(result);

                for (int i = 0; i < handlers.size(); i++) {
                    ConnectionHandler otherHandler = handlers.get(i);
                    
                    if (otherHandler == this) {
                        continue;
                    }

                    try {
                        otherHandler.clientInput.writeObject(result);
                        otherHandler.clientInput.flush();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
               // messagingService();
            } catch (Exception e) {
                e.printStackTrace();
                // TODO: handle exception
            }
        }
        
        clientReception.close();
        handlers.remove(this);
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
