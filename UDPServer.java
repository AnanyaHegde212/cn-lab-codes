import java.net.*;
import java.util.Scanner;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket serverSocket = new DatagramSocket(9876);
             Scanner sc = new Scanner(System.in)) {
            System.out.println("Server is running...");

            while (true) {
                System.out.print("Enter message to send to client: ");
                String message = sc.nextLine();
                byte[] sendData = message.getBytes();

                // Send to client (localhost, port 9877)
                InetAddress clientAddress = InetAddress.getByName("localhost");
                DatagramPacket sendPacket = new DatagramPacket(
                        sendData, sendData.length, clientAddress, 9877);
                serverSocket.send(sendPacket);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Server exiting...");
                    break;
                }
            }
        }
    }
}
