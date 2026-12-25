import java.util.Scanner;

public class CRC_CCITT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String msg = sc.nextLine();
        sc.close();

        int crc = computeCRC(msg.getBytes());
        System.out.printf("CRC-CCITT (16-bit) = 0x%04X%n", crc);
    }

    // Compute CRC-CCITT (poly = 0x1021, init = 0xFFFF)
    static int computeCRC(byte[] data) {
        int poly = 0x1021; // x^16 + x^12 + x^5 + 1
        int crc = 0xFFFF;  // initial value

        for (byte b : data) {
            crc ^= (b & 0xFF) << 8; // bring byte into MSB
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x8000) != 0) {
                    crc = (crc << 1) ^ poly;
                } else {
                    crc <<= 1;
                }
                crc &= 0xFFFF; // keep 16 bits
            }
        }
        return crc;
    }
}
