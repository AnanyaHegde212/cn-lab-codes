import java.util.Scanner;

public class LeakyBucket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bucket size (in packets): ");
        int bucketSize = sc.nextInt();

        System.out.print("Enter output rate (packets/sec): ");
        int outputRate = sc.nextInt();

        System.out.print("Enter number of input packets: ");
        int n = sc.nextInt();

        int[] packets = new int[n];
        System.out.println("Enter incoming packets at each second:");
        for (int i = 0; i < n; i++) {
            packets[i] = sc.nextInt();
        }

        int filled = 0; // current number of packets in bucket

        System.out.println("\nTime\tIncoming\tBucket\tSent\tDropped");
        for (int i = 0; i < n; i++) {
            int incoming = packets[i];
            System.out.print((i + 1) + "\t" + incoming + "\t\t");

            if (incoming + filled > bucketSize) {
                int dropped = (incoming + filled) - bucketSize;
                filled = bucketSize;
                System.out.print(filled + "\t" + outputRate + "\t" + dropped + "\n");
            } else {
                filled += incoming;
                System.out.print(filled + "\t" + outputRate + "\t0\n");
            }

            filled -= outputRate; // packets leaving bucket
            if (filled < 0) {
                filled = 0;
            }
        }

        sc.close();
    }
}
