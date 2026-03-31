package CNS;

import java.util.Scanner;

public class SubstitutionCipher {

    // Define substitution key
    static final String plain = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static final String cipher = "QWERTYUIOPASDFGHJKLZXCVBNM";

    // Encryption method
    public static String encrypt(String text) {
        text = text.toUpperCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                int index = plain.indexOf(ch);

                if (index != -1) {
                    result.append(cipher.charAt(index));
                } else {
                    result.append(ch);
                }
            } else {
                result.append(ch); // keep spaces/symbols unchanged
            }
        }
        return result.toString();
    }

    // Decryption method
    public static String decrypt(String text) {
        text = text.toUpperCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                int index = cipher.indexOf(ch);

                if (index != -1) {
                    result.append(plain.charAt(index));
                } else {
                    result.append(ch);
                }
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter message: ");
        String message = sc.nextLine();

        String encrypted = encrypt(message);
        System.out.println("Encrypted Text: " + encrypted);

        String decrypted = decrypt(encrypted);
        System.out.println("Decrypted Text: " + decrypted);

        sc.close();
    }
}