import javax.crypto.*;
import java.util.*;
import java.util.Base64;

public class DESDemo {
    public static void main(String[] args) {
        try {
            // Generate DES key
            KeyGenerator keyGen = KeyGenerator.getInstance("DES");
            SecretKey secretKey = keyGen.generateKey();

            // Take input
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter text: ");
            String plainText = sc.nextLine();

            // Encrypt
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            String encryptedText = Base64.getEncoder()
                    .encodeToString(cipher.doFinal(plainText.getBytes()));
            System.out.println("Encrypted: " + encryptedText);

            // Decrypt
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            String decryptedText = new String(cipher.doFinal(
                    Base64.getDecoder().decode(encryptedText)));
            System.out.println("Decrypted: " + decryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}