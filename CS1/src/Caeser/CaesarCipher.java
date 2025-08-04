package Caeser;
import java.util.Scanner;

public class CaesarCipher {

    // Method to encrypt text
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isUpperCase(character) ? 'A' : 'a';
                char shifted = (char) ((character - base + shift) % 26 + base);
                result.append(shifted);
            } else {
                result.append(character); // Keep punctuation/space
            }
        }

        return result.toString();
    }

    // Method to decrypt text
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("🔐 Welcome to the Caesar Cipher Program");

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter message to encrypt: ");
                    String plaintext = scanner.nextLine();
                    System.out.print("Enter shift value (0-25): ");
                    int shiftEncrypt = scanner.nextInt();
                    scanner.nextLine();
                    String encrypted = encrypt(plaintext, shiftEncrypt);
                    System.out.println("🔒 Encrypted Message: " + encrypted);
                    break;

                case 2:
                    System.out.print("Enter message to decrypt: ");
                    String ciphertext = scanner.nextLine();
                    System.out.print("Enter shift value (0-25): ");
                    int shiftDecrypt = scanner.nextInt();
                    scanner.nextLine();
                    String decrypted = decrypt(ciphertext, shiftDecrypt);
                    System.out.println("🔓 Decrypted Message: " + decrypted);
                    break;

                case 3:
                    System.out.println("👋 Exiting program. Stay secure!");
                    break;

                default:
                    System.out.println("❗ Invalid choice. Please select 1, 2, or 3.");
            }

        } while (choice != 3);

        scanner.close();
    }
}
