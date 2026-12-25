import java.math.BigInteger;
import java.util.Scanner;

public class SimpleRSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Select two prime numbers
        int p = 17;
        int q = 11;

        // Step 2: Compute n = p * q
        int n = p * q;

        // Step 3: Compute phi = (p - 1) * (q - 1)
        int phi = (p - 1) * (q - 1);

        // Step 4: Choose e such that 1 < e < phi and gcd(e, phi) = 1
        int e = 7; // public key exponent

        // Step 5: Compute d, the modular inverse of e mod phi
        int d = 23; // private key exponent for this small example

        System.out.println("Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        // Step 6: Get message from user
        System.out.print("Enter message (number) to encrypt: ");
        int msg = sc.nextInt();
        if (msg < 0 || msg >= n) {
            System.out.println("Enter a message number from 0 to " + (n - 1) + ".");
            sc.close();
            return;
        }

        // Encryption: c = (msg^e) % n
        int cipher = modExp(msg, e, n);
        System.out.println("Encrypted message: " + cipher);

        // Decryption: m = (cipher^d) % n
        int decrypted = modExp(cipher, d, n);
        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }

    // Function to compute (base^exp) % mod using BigInteger
    public static int modExp(int base, int exp, int mod) {
        BigInteger bBase = BigInteger.valueOf(base);
        BigInteger bExp = BigInteger.valueOf(exp);
        BigInteger bMod = BigInteger.valueOf(mod);
        return bBase.modPow(bExp, bMod).intValue();
    }
}
