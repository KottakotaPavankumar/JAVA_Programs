package CNS;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class Blowfish_Algorithm {

    public static byte[] encrypt(byte[] key, byte[] data) throws Exception {

        SecretKeySpec secretKey = new SecretKeySpec(key, "Blowfish");
        Cipher cipher = Cipher.getInstance("Blowfish");

        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        return cipher.doFinal(data);
    }

    public static byte[] decrypt(byte[] key, byte[] encrypted) throws Exception {

        SecretKeySpec secretKey = new SecretKeySpec(key, "Blowfish");
        Cipher cipher = Cipher.getInstance("Blowfish");

        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        return cipher.doFinal(encrypted);
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter message:");
        String message = sc.nextLine();

        // Generate Blowfish key
        KeyGenerator keyGen = KeyGenerator.getInstance("Blowfish");
        keyGen.init(128);
        SecretKey key = keyGen.generateKey();
        byte[] rawKey = key.getEncoded();

        // Encrypt
        byte[] encrypted = encrypt(rawKey, message.getBytes("UTF-8"));

        // Encode to Base64 (readable format)
        String encryptedText = Base64.getEncoder().encodeToString(encrypted);

        System.out.println("\n Encrypted Data:");
        System.out.println(encryptedText);

        // Decrypt
        byte[] decoded = Base64.getDecoder().decode(encryptedText);
        byte[] decrypted = decrypt(rawKey, decoded);

        System.out.println("\n Decrypted Data:");
        System.out.println(new String(decrypted, "UTF-8"));

        sc.close();
    }
}