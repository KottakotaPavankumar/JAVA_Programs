package CNS;

import java.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.spec.KeySpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

public class DESAlgorithm {

    private static final String UNICODE_FORMAT = "UTF8";
    public static final String DES_ENCRYPTION_SCHEME = "DES";

    private KeySpec myKeySpec;
    private SecretKeyFactory mySecretKeyFactory;
    private Cipher cipher;
    byte[] keyAsBytes;
    private String myEncryptionKey;
    private String myEncryptionScheme;
    SecretKey key;

    static BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

    public DESAlgorithm() throws Exception {
        myEncryptionKey = "ThisIsSe"; // DES requires 8-byte key
        myEncryptionScheme = DES_ENCRYPTION_SCHEME;

        keyAsBytes = myEncryptionKey.getBytes(UNICODE_FORMAT);
        myKeySpec = new DESKeySpec(keyAsBytes);

        mySecretKeyFactory =
                SecretKeyFactory.getInstance(myEncryptionScheme);
        cipher = Cipher.getInstance(myEncryptionScheme);
        key = mySecretKeyFactory.generateSecret(myKeySpec);
    }

    public String encrypt(String unencryptedString) {
        String encryptedString = null;
        try {
            cipher.init(Cipher.ENCRYPT_MODE, key);

            byte[] plainText =
                    unencryptedString.getBytes(UNICODE_FORMAT);

            byte[] encryptedText = cipher.doFinal(plainText);

            Base64.Encoder base64encoder =
                    Base64.getEncoder();

            encryptedString =
                    base64encoder.encodeToString(encryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return encryptedString;
    }

    public String decrypt(String encryptedString) {
        String decryptedText = null;
        try {
            cipher.init(Cipher.DECRYPT_MODE, key);

            Base64.Decoder base64decoder =
                    Base64.getDecoder();

            byte[] encryptedText =
                    base64decoder.decode(encryptedString);

            byte[] plainText =
                    cipher.doFinal(encryptedText);

            decryptedText = new String(plainText);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return decryptedText;
    }

    public static void main(String args[]) throws Exception {

        System.out.print("Enter the string: ");

        DESAlgorithm myEncryptor = new DESAlgorithm();

        String stringToEncrypt = br.readLine();

        String encrypted =
                myEncryptor.encrypt(stringToEncrypt);

        String decrypted =
                myEncryptor.decrypt(encrypted);

        System.out.println("\n String To Encrypt: "
                + stringToEncrypt);

        System.out.println("\n Encrypted Value: "
                + encrypted);

        System.out.println("\n Decrypted String: "
                + decrypted);
    }
}