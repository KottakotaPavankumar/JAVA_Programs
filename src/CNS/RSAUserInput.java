package CNS;

import java.math.BigInteger;
import java.util.Scanner;

public class RSAUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Take prime numbers from user
        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();

        System.out.print("Enter prime number q: ");
        BigInteger q = sc.nextBigInteger();

        // Step 2: Compute n = p * q
        BigInteger n = p.multiply(q);

        // Step 3: Compute phi = (p-1)*(q-1)
        BigInteger phi = (p.subtract(BigInteger.ONE))
                .multiply(q.subtract(BigInteger.ONE));

        // Step 4: Take e from user
        System.out.print("Enter value of e (1 < e < phi and gcd(e, phi) = 1): ");
        BigInteger e = sc.nextBigInteger();

        // Validate e
        if (e.compareTo(BigInteger.ONE) <= 0 || e.compareTo(phi) >= 0) {
            System.out.println("Invalid e! It must satisfy 1 < e < phi.");
            sc.close();
            return;
        }

        if (!phi.gcd(e).equals(BigInteger.ONE)) {
            System.out.println("Invalid e! gcd(e, phi) must be 1.");
            sc.close();
            return;
        }

        // Step 5: Compute d
        BigInteger d = e.modInverse(phi);

        // Display keys
        System.out.println("\n Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        // Step 6: Take message
        System.out.print("\n Enter message (number < n): ");
        BigInteger message = sc.nextBigInteger();

        if (message.compareTo(n) >= 0) {
            System.out.println("Message must be less than n!");
            sc.close();
            return;
        }

        // Step 7: Encryption
        BigInteger cipher = message.modPow(e, n);
        System.out.println("Encrypted message: " + cipher);

        // Step 8: Decryption
        BigInteger decrypted = cipher.modPow(d, n);
        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }
}