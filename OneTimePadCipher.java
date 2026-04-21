public class OneTimePadCipher {
    private static String cleanText(String text) {
        return text.toUpperCase().replaceAll("[^A-Z]", ""); // [cite: 477]
    }

    public static String encrypt(String plaintext, String key) {
        String cleanP = cleanText(plaintext);
        String cleanK = cleanText(key);
        if (cleanP.length() != cleanK.length()) throw new IllegalArgumentException("Length mismatch"); // [cite: 483-485]
        
        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < cleanP.length(); i++) {
            int p = cleanP.charAt(i) - 'A';
            int k = cleanK.charAt(i) - 'A';
            int encryptedIndex = (p + k) % 26; // [cite: 497]
            ciphertext.append((char) ('A' + encryptedIndex)); // [cite: 499]
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, String key) {
        String cleanC = cleanText(ciphertext);
        String cleanK = cleanText(key);
        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < cleanC.length(); i++) {
            int c = cleanC.charAt(i) - 'A';
            int k = cleanK.charAt(i) - 'A';
            int decryptedIndex = (c - k + 26) % 26; // [cite: 511-514]
            plaintext.append((char) ('A' + decryptedIndex)); // [cite: 516]
        }
        return plaintext.toString();
    }

    public static void main(String[] args) {
        String message = "SENDHELP"; // [cite: 525]
        String key = "XMCKLGKR"; // [cite: 526]
        String encrypted = encrypt(message, key);
        System.out.println("Encrypted: " + encrypted); // [cite: 533]
        System.out.println("Decrypted: " + decrypt(encrypted, key)); // [cite: 537]
    }
}

// compile : javac OneTimePadCipher.java
// run : java OneTimePadCipher