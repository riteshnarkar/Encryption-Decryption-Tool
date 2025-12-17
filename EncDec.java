/**
 * EncDec - Utility class containing encryption and decryption methods
 * for various cipher algorithms including Caesar, Vigenère, Rail Fence, 
 * Atbash, and Vernam ciphers.
 * 
 * @author YourName
 * @version 1.0
 */
public class EncDec {
    
    // ==================== CAESAR CIPHER ====================
    
    /**
     * Encrypts text using Caesar Cipher algorithm
     * @param text The plaintext to encrypt
     * @param key The shift value (0-25)
     * @return The encrypted ciphertext
     */
    public static String encryptCaesar(String text, int key) {
        StringBuilder result = new StringBuilder();
        key = key % 26; // Handle keys greater than 25
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            // Encrypt uppercase letters
            if (Character.isUpperCase(ch)) {
                char encrypted = (char) (((ch - 'A' + key) % 26) + 'A');
                result.append(encrypted);
            }
            // Encrypt lowercase letters
            else if (Character.isLowerCase(ch)) {
                char encrypted = (char) (((ch - 'a' + key) % 26) + 'a');
                result.append(encrypted);
            }
            // Keep non-alphabetic characters unchanged
            else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    /**
     * Decrypts text using Caesar Cipher algorithm
     * @param text The ciphertext to decrypt
     * @param key The shift value used for encryption
     * @return The decrypted plaintext
     */
    public static String decryptCaesar(String text, int key) {
        // Decryption is encryption with negative key
        return encryptCaesar(text, 26 - (key % 26));
    }
    
    // ==================== VIGENÈRE CIPHER ====================
    
    /**
     * Encrypts text using Vigenère Cipher algorithm
     * @param text The plaintext to encrypt
     * @param key The keyword for encryption
     * @return The encrypted ciphertext
     */
    public static String encryptVigenere(String text, String key) {
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase().replaceAll("[^A-Z]", ""); // Clean key
        
        if (key.isEmpty()) {
            return text; // Return original text if key is empty
        }
        
        int keyIndex = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            if (Character.isLetter(ch)) {
                char keyChar = key.charAt(keyIndex % key.length());
                int shift = keyChar - 'A';
                
                if (Character.isUpperCase(ch)) {
                    char encrypted = (char) (((ch - 'A' + shift) % 26) + 'A');
                    result.append(encrypted);
                } else {
                    char encrypted = (char) (((ch - 'a' + shift) % 26) + 'a');
                    result.append(encrypted);
                }
                keyIndex++;
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    /**
     * Decrypts text using Vigenère Cipher algorithm
     * @param text The ciphertext to decrypt
     * @param key The keyword used for encryption
     * @return The decrypted plaintext
     */
    public static String decryptVigenere(String text, String key) {
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase().replaceAll("[^A-Z]", ""); // Clean key
        
        if (key.isEmpty()) {
            return text; // Return original text if key is empty
        }
        
        int keyIndex = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            if (Character.isLetter(ch)) {
                char keyChar = key.charAt(keyIndex % key.length());
                int shift = keyChar - 'A';
                
                if (Character.isUpperCase(ch)) {
                    char decrypted = (char) (((ch - 'A' - shift + 26) % 26) + 'A');
                    result.append(decrypted);
                } else {
                    char decrypted = (char) (((ch - 'a' - shift + 26) % 26) + 'a');
                    result.append(decrypted);
                }
                keyIndex++;
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    // ==================== RAIL FENCE CIPHER ====================
    
    /**
     * Encrypts text using Rail Fence Cipher algorithm
     * @param text The plaintext to encrypt
     * @param key The number of rails (rows)
     * @return The encrypted ciphertext
     */
    public static String encryptRailFence(String text, int key) {
        if (key <= 1 || key >= text.length()) {
            return text; // Return original text if key is invalid
        }
        
        // Create rail matrix
        char[][] rail = new char[key][text.length()];
        
        // Initialize with null characters
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {
                rail[i][j] = '\n';
            }
        }
        
        // Fill the rail matrix in zigzag pattern
        boolean directionDown = false;
        int row = 0;
        
        for (int i = 0; i < text.length(); i++) {
            // Check direction of movement
            if (row == 0 || row == key - 1) {
                directionDown = !directionDown;
            }
            
            // Place the character
            rail[row][i] = text.charAt(i);
            
            // Move to next row
            if (directionDown) {
                row++;
            } else {
                row--;
            }
        }
        
        // Read the matrix row-wise to get cipher text
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {
                if (rail[i][j] != '\n') {
                    result.append(rail[i][j]);
                }
            }
        }
        
        return result.toString();
    }
    
    /**
     * Decrypts text using Rail Fence Cipher algorithm
     * @param text The ciphertext to decrypt
     * @param key The number of rails used for encryption
     * @return The decrypted plaintext
     */
    public static String decryptRailFence(String text, int key) {
        if (key <= 1 || key >= text.length()) {
            return text; // Return original text if key is invalid
        }
        
        // Create rail matrix
        char[][] rail = new char[key][text.length()];
        
        // Initialize with null characters
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {
                rail[i][j] = '\n';
            }
        }
        
        // Mark the positions in zigzag pattern
        boolean directionDown = false;
        int row = 0;
        
        for (int i = 0; i < text.length(); i++) {
            if (row == 0 || row == key - 1) {
                directionDown = !directionDown;
            }
            
            rail[row][i] = '*'; // Mark position
            
            if (directionDown) {
                row++;
            } else {
                row--;
            }
        }
        
        // Fill the rail matrix with cipher text
        int index = 0;
        for (int i = 0; i < key; i++) {
            for (int j = 0; j < text.length(); j++) {
                if (rail[i][j] == '*' && index < text.length()) {
                    rail[i][j] = text.charAt(index++);
                }
            }
        }
        
        // Read the matrix in zigzag pattern to get plain text
        StringBuilder result = new StringBuilder();
        directionDown = false;
        row = 0;
        
        for (int i = 0; i < text.length(); i++) {
            if (row == 0 || row == key - 1) {
                directionDown = !directionDown;
            }
            
            if (rail[row][i] != '\n') {
                result.append(rail[row][i]);
            }
            
            if (directionDown) {
                row++;
            } else {
                row--;
            }
        }
        
        return result.toString();
    }
    
    // ==================== ATBASH CIPHER ====================
    
    /**
     * Encrypts text using Atbash Cipher algorithm
     * @param text The plaintext to encrypt
     * @return The encrypted ciphertext
     */
    public static String encryptAtbash(String text) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            // Encrypt uppercase letters (A->Z, B->Y, etc.)
            if (Character.isUpperCase(ch)) {
                char encrypted = (char) ('Z' - (ch - 'A'));
                result.append(encrypted);
            }
            // Encrypt lowercase letters (a->z, b->y, etc.)
            else if (Character.isLowerCase(ch)) {
                char encrypted = (char) ('z' - (ch - 'a'));
                result.append(encrypted);
            }
            // Keep non-alphabetic characters unchanged
            else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    /**
     * Decrypts text using Atbash Cipher algorithm
     * @param text The ciphertext to decrypt
     * @return The decrypted plaintext
     */
    public static String decryptAtbash(String text) {
        // Atbash is symmetric - encryption and decryption are the same
        return encryptAtbash(text);
    }
    
    // ==================== VERNAM CIPHER ====================
    
    /**
     * Encrypts text using Vernam Cipher (One-time pad) algorithm
     * Returns result as hexadecimal string for proper display
     * @param text The plaintext to encrypt
     * @param key The key (should be same length as text for true OTP)
     * @return The encrypted ciphertext as hex string
     */
    public static String encryptVernam(String text, String key) {
        StringBuilder result = new StringBuilder();
        
        // Extend key if shorter than text
        String extendedKey = extendKey(key, text.length());
        
        for (int i = 0; i < text.length(); i++) {
            char textChar = text.charAt(i);
            char keyChar = extendedKey.charAt(i);
            
            // XOR operation
            int encrypted = textChar ^ keyChar;
            
            // Convert to hex for proper display (2 digits, uppercase)
            result.append(String.format("%02X", encrypted));
        }
        
        return result.toString();
    }
    
    /**
     * Decrypts text using Vernam Cipher algorithm
     * Expects input as hexadecimal string
     * @param hexText The ciphertext as hex string to decrypt
     * @param key The key used for encryption
     * @return The decrypted plaintext
     */
    public static String decryptVernam(String hexText, String key) {
        StringBuilder result = new StringBuilder();
        
        // Validate hex string length (must be even)
        if (hexText.length() % 2 != 0) {
            return "Invalid hex input - length must be even";
        }
        
        try {
            // Extend key if shorter than original text length
            int originalLength = hexText.length() / 2;
            String extendedKey = extendKey(key, originalLength);
            
            // Process hex pairs
            for (int i = 0; i < hexText.length(); i += 2) {
                // Get hex pair and convert to integer
                String hexPair = hexText.substring(i, i + 2);
                int encryptedValue = Integer.parseInt(hexPair, 16);
                
                // Get corresponding key character
                char keyChar = extendedKey.charAt(i / 2);
                
                // XOR to decrypt (same operation as encryption)
                char decrypted = (char) (encryptedValue ^ keyChar);
                result.append(decrypted);
            }
            
        } catch (NumberFormatException e) {
            return "Invalid hex input - contains non-hex characters";
        }
        
        return result.toString();
    }
    
    /**
     * Helper method to extend key to match text length
     * @param key The original key
     * @param length The desired length
     * @return Extended key
     */
    private static String extendKey(String key, int length) {
        if (key.isEmpty()) {
            return "A".repeat(length); // Default key if empty
        }
        
        StringBuilder extended = new StringBuilder();
        for (int i = 0; i < length; i++) {
            extended.append(key.charAt(i % key.length()));
        }
        return extended.toString();
    }
}