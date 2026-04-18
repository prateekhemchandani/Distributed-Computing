import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(9999);
        Socket socket = server.accept();

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

        String message;
        while((message = input.readLine())!=null && !message.equals("exit")){
            System.out.println("Server recieved message succesfully");
            output.println("Echo: "+message);
        }
        socket.close();
        server.close();
    }
}
