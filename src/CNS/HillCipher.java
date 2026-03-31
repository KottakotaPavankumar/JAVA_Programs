package CNS;

import java.util.Scanner;

public class HillCipher {

    static int[][] keyMatrix = new int[2][2];
    static int[][] inverseKeyMatrix = new int[2][2];

    // Function to find modular inverse
    static int modInverse(int a, int m) {
        a = (a % m + m) % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1)
                return x;
        }
        return -1;
    }

    // Find inverse of key matrix
    static boolean findInverse() {
        int det = keyMatrix[0][0] * keyMatrix[1][1]
                - keyMatrix[0][1] * keyMatrix[1][0];

        det = (det % 26 + 26) % 26;

        int detInverse = modInverse(det, 26);
        if (detInverse == -1)
            return false;

        // Adjoint matrix
        inverseKeyMatrix[0][0] = keyMatrix[1][1];
        inverseKeyMatrix[0][1] = -keyMatrix[0][1];
        inverseKeyMatrix[1][0] = -keyMatrix[1][0];
        inverseKeyMatrix[1][1] = keyMatrix[0][0];

        // Multiply adjoint with determinant inverse
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                inverseKeyMatrix[i][j] =
                        (inverseKeyMatrix[i][j] * detInverse) % 26;

                // Fix negative values
                inverseKeyMatrix[i][j] =
                        (inverseKeyMatrix[i][j] + 26) % 26;
            }
        }

        return true;
    }

    // Clean message (remove spaces & non-letters)
    static String cleanText(String text) {
        return text.replaceAll("[^A-Z]", "");
    }

    // Encryption
    static String encrypt(String message) {
        StringBuilder cipher = new StringBuilder();

        for (int i = 0; i < message.length(); i += 2) {
            int x1 = message.charAt(i) - 'A';
            int x2 = message.charAt(i + 1) - 'A';

            int c1 = (keyMatrix[0][0] * x1 + keyMatrix[0][1] * x2) % 26;
            int c2 = (keyMatrix[1][0] * x1 + keyMatrix[1][1] * x2) % 26;

            cipher.append((char) ((c1 + 26) % 26 + 'A'));
            cipher.append((char) ((c2 + 26) % 26 + 'A'));
        }

        return cipher.toString();
    }

    // Decryption
    static String decrypt(String cipher) {
        StringBuilder message = new StringBuilder();

        for (int i = 0; i < cipher.length(); i += 2) {
            int x1 = cipher.charAt(i) - 'A';
            int x2 = cipher.charAt(i + 1) - 'A';

            int m1 = (inverseKeyMatrix[0][0] * x1 +
                      inverseKeyMatrix[0][1] * x2) % 26;
            int m2 = (inverseKeyMatrix[1][0] * x1 +
                      inverseKeyMatrix[1][1] * x2) % 26;

            message.append((char) ((m1 + 26) % 26 + 'A'));
            message.append((char) ((m2 + 26) % 26 + 'A'));
        }

        return message.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 2x2 key matrix (4 numbers):");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                keyMatrix[i][j] = sc.nextInt();
            }
        }

        sc.nextLine(); // Clear buffer

        System.out.println("Enter message:");
        String message = sc.nextLine().toUpperCase();

        message = cleanText(message);

        // If message length is odd, add 'X'
        if (message.length() % 2 != 0)
            message += "X";

        if (!findInverse()) {
            System.out.println("Key matrix is not invertible!");
            sc.close();
            return;
        }

        String cipher = encrypt(message);
        System.out.println("Encrypted Text: " + cipher);

        String decrypted = decrypt(cipher);
        System.out.println("Decrypted Text: " + decrypted);

        sc.close();
    }
}