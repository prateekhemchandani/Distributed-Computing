// Server.java for Group Communication using Sockets
import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static List<ClientHandler> clients = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(9999);
        System.out.println("Server started...");

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected");

            ClientHandler client = new ClientHandler(socket);
            clients.add(client);
            client.start();
        }
    }
    // Thread for each client
    static class ClientHandler extends Thread {
        Socket socket;
        BufferedReader in;
        PrintWriter out;
        ClientHandler(Socket s) throws Exception {
            socket = s;
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
        }
        public void run() {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println("Received: " + msg);
                    // broadcast to all
                    for (ClientHandler c : clients) {
                        c.out.println(msg);
                    }
                }
            } catch (Exception e) {}
        }
    }
}