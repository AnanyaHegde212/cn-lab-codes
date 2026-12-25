import java.util.Scanner;

public class SlidingWindowProtocol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sender window size
        System.out.print("Enter window size: ");
        int windowSize = sc.nextInt();

        // Number of frames to be sent
        System.out.print("Enter number of frames to send: ");
        int totalFrames = sc.nextInt();

        int sent = 0; // count of acknowledged frames
        while (sent < totalFrames) {
            // Send frames within the window
            System.out.println("\n--- Sending Window ---");
            for (int i = 0; i < windowSize && sent + i < totalFrames; i++) {
                System.out.println("Frame " + (sent + i) + " sent.");
            }

            // Simulate ACK reception
            System.out.print("Enter last Acknowledgement received (frame number): ");
            int ack = sc.nextInt();
            if (ack >= sent && ack < totalFrames) {
                // Slide the window
                sent = ack + 1;
                System.out.println("Sliding window... Next frame to send: " + sent);
            } else {
                // If invalid ACK, assume timeout and resend
                System.out.println("Invalid ACK! Resending window from Frame " + sent);
            }
        }

        System.out.println("\nAll frames successfully sent and acknowledged!");
        sc.close();
    }
}
