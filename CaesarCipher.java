public class CaesarCipher {
    public static String encrypt(String plaintext, int shiftKey) {
        StringBuilder ciphertext = new StringBuilder();
        int normalizedKey = shiftKey % 26; //

        for (int i = 0; i < plaintext.length(); i++) {
            char charToEncrypt = plaintext.charAt(i); //
            if (charToEncrypt >= 'A' && charToEncrypt <= 'Z') {
                char encryptedChar = (char) ('A' + (charToEncrypt - 'A' + normalizedKey) % 26); //
                ciphertext.append(encryptedChar);
            } else if (charToEncrypt >= 'a' && charToEncrypt <= 'z') {
                char encryptedChar = (char) ('a' + (charToEncrypt - 'a' + normalizedKey) % 26); //
                ciphertext.append(encryptedChar);
            } else {
                ciphertext.append(charToEncrypt); //
            }
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, int shiftKey) {
        int decryptionKey = (26 - (shiftKey % 26)) % 26; //
        return encrypt(ciphertext, decryptionKey); //
    }

    public static void main(String[] args) {
        String originalMessage = "The quick brown fox jumps over the lazy dog."; //
        int key = 7; //
        
        System.out.println("Original Message: " + originalMessage);
        String encrypted = encrypt(originalMessage, key);
        System.out.println("Encrypted Message (Ciphertext): " + encrypted); //
        System.out.println("Decrypted Message (Plaintext): " + decrypt(encrypted, key)); //
    }
}

// compile : javac CaesarCipher.java
// run : java CaesarCipher