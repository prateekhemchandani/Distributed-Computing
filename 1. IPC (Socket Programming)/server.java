import java.io.*;
import java.net.*;

public class server {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(9999);
        Socket socket = serverSocket.accept();
        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
        String message;

        while (true) {
            message = input.readLine();
            if (message == null || message.equals("exit")) {
                System.out.println("Client disconnected");
                break;
            }

            System.out.println("Received from client: " + message);
            output.println("Server recieved the message: " + message);
        }

        socket.close();
        serverSocket.close();
    }
}