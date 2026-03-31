package CNS;

import java.util.Scanner;

class CaesarCipher {

    // Method for Encryption
    static String encrypt(String text, int key) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result += (char) ((ch - 'A' + key) % 26 + 'A');
            } 
            else if (ch >= 'a' && ch <= 'z') {
                result += (char) ((ch - 'a' + key) % 26 + 'a');
            } 
            else {
                result += ch;
            }
        }
        return result;
    }

    // Method for Decryption
    static String decrypt(String text, int key) {
        return encrypt(text, 26 - key);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the message: ");
        String message = sc.nextLine();

        System.out.print("Enter the key value: ");
        int key = sc.nextInt();

        String encrypted = encrypt(message, key);
        String decrypted = decrypt(encrypted, key);

        System.out.println("\nOriginal Message : " + message);
        System.out.println("\nEncrypted Message: " + encrypted);
        System.out.println("\nDecrypted Message: " + decrypted);

        sc.close();
    }
}