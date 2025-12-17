import java.util.Scanner;

/**
 * EncryptionDecryptionTool - Main driver class for the console-based
 * encryption and decryption tool. Provides a menu-driven interface
 * for users to select algorithms and perform operations.
 * 
 * @author YourName
 * @version 1.0
 */
public class EncryptionDecryptionTool {
    
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║        ENCRYPTION & DECRYPTION TOOL      ║");
        System.out.println("║               Version 1.0                ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
        
        boolean continueProgram = true;
        
        while (continueProgram) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice (1-2): ");
                
                switch (choice) {
                    case 1:
                        performEncryption();
                        break;
                    case 2:
                        performDecryption();
                        break;
                    default:
                        System.out.println("❌ Invalid choice! Please enter 1 or 2.");
                        continue;
                }
                
                continueProgram = askToContinue();
                
            } catch (Exception e) {
                System.out.println("❌ An error occurred: " + e.getMessage());
                System.out.println("Please try again.\n");
            }
        }
        
        System.out.println("\n🎉 Thank you for using the Encryption & Decryption Tool!");
        System.out.println("Goodbye! 👋");
        scanner.close();
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMainMenu() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│                MAIN MENU                │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. Encrypt Message                     │");
        System.out.println("│  2. Decrypt Message                     │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("\n");
    }
    
    /**
     * Displays the algorithm selection menu
     */
    private static void displayAlgorithmMenu() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│            SELECT ALGORITHM             │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  1. Caesar Cipher                       │");
        System.out.println("│  2. Vigenère Cipher                     │");
        System.out.println("│  3. Rail Fence Cipher                   │");
        System.out.println("│  4. Atbash Cipher                       │");
        System.out.println("│  5. Vernam Cipher (One-time pad)        │");
        System.out.println("└─────────────────────────────────────────┘");
    }
    
    /**
     * Performs encryption based on user's algorithm choice
     */
    private static void performEncryption() {
        System.out.println("\n------------| ENCRYPTION MODE |------------");
        displayAlgorithmMenu();
        
        int algorithm = getIntInput("Choose algorithm (1-5): ");
        if (algorithm < 1 || algorithm > 5) {
            System.out.println(" Invalid algorithm choice!");
            return;
        }
        
        System.out.print("\nEnter message to encrypt: ");
        String message = scanner.nextLine();
        
        if (message.trim().isEmpty()) {
            System.out.println(" Message cannot be empty!");
            return;
        }
        
        String result = "";
        
        switch (algorithm) {
            case 1: // Caesar Cipher
                int caesarKey = getIntInput("Enter shift value (0-25): ");
                result = EncDec.encryptCaesar(message, caesarKey);
                System.out.println("\n---- ENCRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Caesar Cipher");
                System.out.println("Key: " + caesarKey);
                break;
                
            case 2: // Vigenère Cipher
                System.out.print("Enter keyword: ");
                String vigenereKey = scanner.nextLine();
                if (vigenereKey.trim().isEmpty()) {
                    System.out.println(" Keyword cannot be empty!");
                    return;
                }
                result = EncDec.encryptVigenere(message, vigenereKey);
                System.out.println("\n---- ENCRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Vigenère Cipher");
                System.out.println("Key: " + vigenereKey);
                break;
                
            case 3: // Rail Fence Cipher
                int railKey = getIntInput("Enter number of rails: ");
                if (railKey < 2) {
                    System.out.println(" Number of rails must be at least 2!");
                    return;
                }
                result = EncDec.encryptRailFence(message, railKey);
                System.out.println("\n---- ENCRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Rail Fence Cipher");
                System.out.println("Key: " + railKey + " rails");
                break;
                
            case 4: // Atbash Cipher
                result = EncDec.encryptAtbash(message);
                System.out.println("\n---- ENCRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Atbash Cipher");
                System.out.println("Key: Not required (substitution cipher)");
                break;
                
            case 5: // Vernam Cipher
                System.out.print("Enter key (for true OTP, key should be same length as message): ");
                String vernamKey = scanner.nextLine();
                if (vernamKey.trim().isEmpty()) {
                    System.out.println(" Key cannot be empty!");
                    return;
                }
                result = EncDec.encryptVernam(message, vernamKey);
                System.out.println("\n---- ENCRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Vernam Cipher (One-time pad)");
                System.out.println("Key: " + vernamKey);
                if (vernamKey.length() < message.length()) {
                    System.out.println("  Note: Key is shorter than message (not true OTP)");
                }
                break;
        }
        
        System.out.println("Original Message: " + message);
        System.out.println("Encrypted Result: " + result);
    }
    
    /**
     * Performs decryption based on user's algorithm choice
     */
    private static void performDecryption() {
        System.out.println("\n------------| DECRYPTION MODE |------------");
        displayAlgorithmMenu();
        
        int algorithm = getIntInput("Choose algorithm (1-5): ");
        if (algorithm < 1 || algorithm > 5) {
            System.out.println(" Invalid algorithm choice!");
            return;
        }
        
        System.out.print("\nEnter message to decrypt: ");
        String message = scanner.nextLine();
        
        if (message.trim().isEmpty()) {
            System.out.println(" Message cannot be empty!");
            return;
        }
        
        String result = "";
        
        switch (algorithm) {
            case 1: // Caesar Cipher
                int caesarKey = getIntInput("Enter shift value used for encryption: ");
                result = EncDec.decryptCaesar(message, caesarKey);
                System.out.println("\n---- DECRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Caesar Cipher");
                System.out.println("Key: " + caesarKey);
                break;
                
            case 2: // Vigenère Cipher
                System.out.print("Enter keyword used for encryption: ");
                String vigenereKey = scanner.nextLine();
                if (vigenereKey.trim().isEmpty()) {
                    System.out.println(" Keyword cannot be empty!");
                    return;
                }
                result = EncDec.decryptVigenere(message, vigenereKey);
                System.out.println("\n---- DECRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Vigenère Cipher");
                System.out.println("Key: " + vigenereKey);
                break;
                
            case 3: // Rail Fence Cipher
                int railKey = getIntInput("Enter number of rails used for encryption: ");
                if (railKey < 2) {
                    System.out.println(" Number of rails must be at least 2!");
                    return;
                }
                result = EncDec.decryptRailFence(message, railKey);
                System.out.println("\n---- DECRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Rail Fence Cipher");
                System.out.println("Key: " + railKey + " rails");
                break;
                
            case 4: // Atbash Cipher
                result = EncDec.decryptAtbash(message);
                System.out.println("\n---- DECRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Atbash Cipher");
                System.out.println("Key: Not required (substitution cipher)");
                break;
                
            case 5: // Vernam Cipher
                System.out.print("Enter key used for encryption: ");
                String vernamKey = scanner.nextLine();
                if (vernamKey.trim().isEmpty()) {
                    System.out.println(" Key cannot be empty!");
                    return;
                }
                result = EncDec.decryptVernam(message, vernamKey);
                System.out.println("\n---- DECRYPTION SUCCESSFUL! ----");
                System.out.println("Algorithm: Vernam Cipher (One-time pad)");
                System.out.println("Key: " + vernamKey);
                break;
        }
        
        System.out.println("Encrypted Message: " + message);
        System.out.println("Decrypted Result: " + result);
    }
    
    /**
     * Gets integer input from user with error handling
     * @param prompt The prompt message to display
     * @return The integer entered by user
     */
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Please enter a valid number!");
            }
        }
    }
    
    /**
     * Asks user if they want to continue using the program
     * @return true if user wants to continue, false otherwise
     */
    private static boolean askToContinue() {
        System.out.println("\n" + "═".repeat(45));
        System.out.print("Do you want to perform another operation? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();
        
        return choice.equals("y") || choice.equals("yes");
    }
}