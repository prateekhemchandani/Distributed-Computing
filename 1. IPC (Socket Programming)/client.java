import java.io.*;
import java.net.*;
import java.util.*;

public class client {
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("localhost", 9999);
        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        String message;

        // while(!(message = sc.nextLine()).equals("exit")){
        //     output.println(message);
        //     System.out.println(input.readLine());
        // }

        while(!(message = sc.nextLine()).equals("exit")){
            output.println(message);
            System.out.println(input.readLine());
        }
        sc.close();
        socket.close();
    }   
}
