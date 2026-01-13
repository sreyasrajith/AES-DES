
import javax.crypto.*;
import java.util.*;
import java.util.Base64;

public class AESDemo {
    public static void main(String[] args) {
        try {
            // Generate AES key
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128); // AES supports 128, 192, or 256-bit keys
            SecretKey secretKey = keyGen.generateKey();

            // Take input from user
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter text: ");
            String plainText = sc.nextLine();

            // Encrypt the text
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            String encryptedText = Base64.getEncoder()
                    .encodeToString(encryptedBytes);
            System.out.println("Encrypted: " + encryptedText);

            // Decrypt the text
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decryptedBytes = cipher.doFinal(
                    Base64.getDecoder().decode(encryptedText));
            String decryptedText = new String(decryptedBytes);
            System.out.println("Decrypted: " + decryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
