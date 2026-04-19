// Client.java for Group Communication using Sockets
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {

    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 9999);

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        // Thread to read messages
        new Thread(() -> {
            try {
                String msg;
                while ((msg = input.readLine()) != null) {
                    System.out.println("Message: " + msg);
                }
            } catch (Exception e) {}
        }).start();

        // send messages
        while (true) {
            String msg = sc.nextLine();
            output.println(msg);
        }
    }
}