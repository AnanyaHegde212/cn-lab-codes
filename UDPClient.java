import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket clientSocket = new DatagramSocket(9877)) {
            byte[] receiveData = new byte[1024];
            System.out.println("Client is running. Waiting for messages...");

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                clientSocket.receive(receivePacket);

                String message = new String(
                        receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Message from server: " + message);

                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client exiting...");
                    break;
                }
            }
        }
    }
}
