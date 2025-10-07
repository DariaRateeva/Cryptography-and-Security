import java.util.Scanner;

public class CaesarCipher {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int ALPHABET_SIZE = 26;

    //character to num converter
    private static int charToNum(char c) {
        return ALPHABET.indexOf(c);
    }

    //num to char converter
    private static char numToChar(int num) {
        return ALPHABET.charAt(num);
    }

    //char validator
    private static boolean isValidText(String text) {
        for (char c : text.toCharArray()) {
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || c == ' ')) {
                return false;
            }
        }
        return true;
    }

    //convert to uppercase
    private static String preprocessText(String text) {
        return text.toUpperCase().replaceAll(" ", "");
    }


    // encrypts message
    // Formula: c = ek(x) = (x + k) mod n
    public static String encrypt(String message, int key) {
        StringBuilder encrypted = new StringBuilder();

        for (char c : message.toCharArray()) {
            int x = charToNum(c);
            int encryptedValue = (x + key) % ALPHABET_SIZE;
            encrypted.append(numToChar(encryptedValue));
        }

        return encrypted.toString();
    }

     // decrypts message
     // Formula: m = dk(y) = (y - k) mod n
    public static String decrypt(String ciphertext, int key) {
        StringBuilder decrypted = new StringBuilder();

        for (char c : ciphertext.toCharArray()) {
            int y = charToNum(c);
            int decryptedValue = (y - key + ALPHABET_SIZE) % ALPHABET_SIZE;
            decrypted.append(numToChar(decryptedValue));
        }

        return decrypted.toString();
    }

    //key validator
    private static boolean isValidKey(int key) {
        return key >= 1 && key <= 25;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Caesar Cipher Implementation ===");
        System.out.println("Choose operation:");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");

        int operation;
        while (true) {
            System.out.print("Enter your choice (1 or 2): ");
            try {
                operation = Integer.parseInt(scanner.nextLine());
                if (operation == 1 || operation == 2) {
                    break;
                } else {
                    System.out.println("Please enter 1 for encryption or 2 for decryption.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (1 or 2).");
            }
        }

        // get key
        int key;
        while (true) {
            System.out.print("Enter the key (1-25): ");
            try {
                key = Integer.parseInt(scanner.nextLine());
                if (isValidKey(key)) {
                    break;
                } else {
                    System.out.println("Key must be between 1 and 25 inclusive.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number between 1 and 25.");
            }
        }

        // get input text
        String inputText;
        while (true) {
            if (operation == 1) {
                System.out.print("Enter the message to encrypt: ");
            } else {
                System.out.print("Enter the ciphertext to decrypt: ");
            }

            inputText = scanner.nextLine();

            if (inputText.trim().isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }

            if (isValidText(inputText)) {
                break;
            } else {
                System.out.println("Text must contain only letters (A-Z, a-z) and spaces.");
            }
        }

        String processedText = preprocessText(inputText);
        String result;

        if (operation == 1) {
            result = encrypt(processedText, key);
            System.out.println("\nOriginal message: " + inputText);
            System.out.println("Processed message: " + processedText);
            System.out.println("Encrypted message: " + result);
        } else {
            result = decrypt(processedText, key);
            System.out.println("\nCiphertext: " + inputText);
            System.out.println("Processed ciphertext: " + processedText);
            System.out.println("Decrypted message: " + result);
        }

        scanner.close();
    }
}
