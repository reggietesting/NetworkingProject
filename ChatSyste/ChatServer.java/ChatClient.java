import java.net.*;
import java.io.*;
import java.util.*;

public class ChatClient {
    public static void main(String[] args)
            throws UnknownHostException, IOException, ClassNotFoundException, InterruptedException {
        InetAddress host = InetAddress.getLocalHost();
        Socket newSocket = new Socket(host, 8080);

        SendMessage messageReception = new SendMessage(newSocket);
        messageReception.start();

        RecieveMessage messagesRecieved = new RecieveMessage(newSocket);
        messagesRecieved.start();
    }
}

class SendMessage extends Thread {
    private ObjectOutputStream oos;
    Scanner sc = new Scanner(System.in);

    public SendMessage(Socket socketFound) throws IOException {
        oos = new ObjectOutputStream(socketFound.getOutputStream());
    }

    public void sendMessage() throws IOException {
        String message = sc.nextLine();
        oos.writeObject(message);
        System.out.println("Client sent: " + message);
        sendMessage();
    }

    public synchronized void run() {
        try {
            sendMessage();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}

class RecieveMessage extends Thread {
    private ObjectInputStream ois;

    public RecieveMessage(Socket socketFound) throws IOException {
        ois = new ObjectInputStream(socketFound.getInputStream());
    }

    public void outputMessages() throws IOException {
        while (true) {
            try {
                String foundMessage = (String) ois.readObject();
                System.out.println("Other Client: " + foundMessage);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
    }

    public synchronized void run() {
        try {
            outputMessages();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
