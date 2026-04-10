import java.net.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatClient {
    public static boolean setupUI = false;
    public static JTextArea messageArea;

    public static void setupUI(SendMessage messager) {
        if (setupUI) {return;}
        setupUI = true;

        JFrame frame = new JFrame("Chat");
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(messageArea);
        JTextField textField = new JTextField(20);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(textField, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (textField.getText().equals("")) {
                    return;
                }

                try {
                    String msg = textField.getText();
                    messager.sendMessage(msg);
                    messageArea.append("You: " + msg + "\n");
                    textField.setText("");
                } catch (Exception err) {
                    // TODO: handle exception
                }
            }
        });
    }

    public static void setMessage(String text) {
        while (!setupUI) {}
        messageArea.append("Other: " + text + "\n");
    }

    public static void main(String[] args)
            throws UnknownHostException, IOException, ClassNotFoundException, InterruptedException {
        InetAddress host = InetAddress.getLocalHost();
        Socket newSocket = new Socket(host, 8080);

        SendMessage messageReception = new SendMessage(newSocket);
        //messageReception.start();

        RecieveMessage messagesRecieved = new RecieveMessage(newSocket);
        messagesRecieved.start();

        setupUI(messageReception);
    }
}

class SendMessage extends Thread {
    private ObjectOutputStream oos;
    Scanner sc = new Scanner(System.in);

    public SendMessage(Socket socketFound) throws IOException {
        oos = new ObjectOutputStream(socketFound.getOutputStream());
    }

    public void sendMessage(String message) throws IOException {
        oos.writeObject(message);
        oos.flush();
    }

    //public synchronized void run() {
    //    try {
    //        sendMessage();
    //    } catch (Exception e) {
    //        // TODO: handle exception
    //    }
    //}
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
                ChatClient.setMessage(foundMessage);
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
