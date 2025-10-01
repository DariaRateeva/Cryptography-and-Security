import java.util.Scanner;
import java.util.LinkedHashSet;

public class CaesarCipherWithPermutation {

    private static final String STANDARD_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int ALPHABET_SIZE = 26;


     // alphabet with permutations using the keyword (k2)
    private static String createPermutedAlphabet(String keyword) {
        LinkedHashSet<Character> permutedSet = new LinkedHashSet<>();
        for (char c : keyword.toCharArray()) {
            permutedSet.add(c);
        }
        for (char c : STANDARD_ALPHABET.toCharArray()) {
            permutedSet.add(c);
        }
        StringBuilder permutedAlphabet = new StringBuilder();
        for (char c : permutedSet) {
            permutedAlphabet.append(c);
        }
        return permutedAlphabet.toString();
    }


     // position of a character in the new alphabet
    private static int findPosition(char c, String permutedAlphabet) {
        return permutedAlphabet.indexOf(c);
    }

    //gets character at specific position
    private static char getCharAtPosition(int position, String permutedAlphabet) {
        return permutedAlphabet.charAt(position);
    }

     // encrypt message
     // Formula: c = (x + k1) mod 26
    public static String encrypt(String message, int k1, String permutedAlphabet) {
        StringBuilder encrypted = new StringBuilder();

        for (char c : message.toCharArray()) {
            int position = findPosition(c, permutedAlphabet);
            int newPosition = (position + k1) % ALPHABET_SIZE;
            encrypted.append(getCharAtPosition(newPosition, permutedAlphabet));
        }
        return encrypted.toString();
    }

     // decrypt message
     // Formula: m = (y - k1) mod 26
    public static String decrypt(String ciphertext, int k1, String permutedAlphabet) {
        StringBuilder decrypted = new StringBuilder();

        for (char c : ciphertext.toCharArray()) {
            int position = findPosition(c, permutedAlphabet);
            int newPosition = (position - k1 + ALPHABET_SIZE) % ALPHABET_SIZE;
            decrypted.append(getCharAtPosition(newPosition, permutedAlphabet));
        }
        return decrypted.toString();
    }

     // Validates if k1
    private static boolean isValidK1(int k1) {
        return k1 >= 1 && k1 <= 25;
    }


     // Validates k2 (keyword)
    private static boolean isValidK2(String k2) {
        if (k2.length() < 7) {
            return false;
        }
        for (char c : k2.toCharArray()) {
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                return false;
            }
        }
        return true;
    }


     // validate text
    private static boolean isValidText(String text) {
        for (char c : text.toCharArray()) {
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || c == ' ')) {
                return false;
            }
        }
        return true;
    }


     // text to uppercase and removes spaces
    private static String preprocessText(String text) {
        return text.toUpperCase().replaceAll(" ", "");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Caesar Cipher with Permutation ===");
        System.out.println("This cipher uses two keys:");
        System.out.println("- k1: Caesar shift (1-25)");
        System.out.println("- k2: Keyword for alphabet permutation (min 7 letters)");
        System.out.println();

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

        int k1;
        while (true) {
            System.out.print("Enter k1 (Caesar shift, 1-25): ");
            try {
                k1 = Integer.parseInt(scanner.nextLine());
                if (isValidK1(k1)) {
                    break;
                } else {
                    System.out.println("k1 must be between 1 and 25 inclusive.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number between 1 and 25.");
            }
        }

        String k2;
        while (true) {
            System.out.print("Enter k2 (keyword, min 7 letters): ");
            k2 = scanner.nextLine();

            if (k2.trim().isEmpty()) {
                System.out.println("Keyword cannot be empty.");
                continue;
            }

            if (isValidK2(k2)) {
                break;
            } else {
                System.out.println("Keyword must contain only letters (A-Z, a-z) and have minimum 7 characters.");
                System.out.println("Current length: " + k2.length());
            }
        }

        String processedK2 = preprocessText(k2);
        String permutedAlphabet = createPermutedAlphabet(processedK2);

        System.out.println("\nOriginal alphabet: " + STANDARD_ALPHABET);
        System.out.println("Permuted alphabet: " + permutedAlphabet);

        String inputText;
        while (true) {
            if (operation == 1) {
                System.out.print("\nEnter the message to encrypt: ");
            } else {
                System.out.print("\nEnter the ciphertext to decrypt: ");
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
            result = encrypt(processedText, k1, permutedAlphabet);
            System.out.println("\n=== ENCRYPTION RESULTS ===");
            System.out.println("Original message: " + inputText);
            System.out.println("Processed message: " + processedText);
            System.out.println("ENCRYPTED MESSAGE: " + result);
        } else {
            result = decrypt(processedText, k1, permutedAlphabet);
            System.out.println("\n=== DECRYPTION RESULTS ===");
            System.out.println("Ciphertext: " + inputText);
            System.out.println("Processed ciphertext: " + processedText);
            System.out.println("DECRYPTED MESSAGE: " + result);
        }

        scanner.close();
    }
}
