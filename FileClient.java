import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.print("Enter file name to request: ");
            String fileName = userInput.readLine();
            out.println(fileName); // send file name to server

            System.out.println("\n--- File Content ---");
            String response;
            while ((response = in.readLine()) != null && !response.equals("EOF")) {
                System.out.println(response);
            }
        }
    }
}
