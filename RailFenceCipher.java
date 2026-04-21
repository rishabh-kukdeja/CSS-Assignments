public class RailFenceCipher {
    private static String cleanText(String text) {
        return text.toUpperCase().replaceAll("[^A-Z]", ""); // [cite: 210]
    }

    public static String encrypt(String plaintext, int rails) {
        String clean = cleanText(plaintext);
        int len = clean.length();
        if (rails <= 1 || len <= rails) return clean; // [cite: 215]

        char[][] railMatrix = new char[rails][len];
        int row = 0; boolean down = true;

        for (int i = 0; i < len; i++) {
            railMatrix[row][i] = clean.charAt(i); // [cite: 221]
            if (row == 0) down = true; // [cite: 234]
            else if (row == rails - 1) down = false; // [cite: 228]
            row += down ? 1 : -1; // [cite: 223-225]
        }

        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < len; j++) {
                if (railMatrix[i][j] != 0) ciphertext.append(railMatrix[i][j]); // [cite: 241]
            }
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, int rails) {
        int len = ciphertext.length();
        char[][] railMatrix = new char[rails][len];
        int row = 0; boolean down = true;

        for (int i = 0; i < len; i++) {
            railMatrix[row][i] = '\n'; // [cite: 254]
            if (row == 0) down = true;
            else if (row == rails - 1) down = false;
            row += down ? 1 : -1;
        }

        int index = 0;
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < len; j++) {
                if (railMatrix[i][j] == '\n' && index < len) {
                    railMatrix[i][j] = ciphertext.charAt(index++); // [cite: 275-276]
                }
            }
        }

        StringBuilder plaintext = new StringBuilder();
        row = 0; down = true;
        for (int i = 0; i < len; i++) {
            plaintext.append(railMatrix[row][i]); // [cite: 285]
            if (row == 0) down = true;
            else if (row == rails - 1) down = false;
            row += down ? 1 : -1;
        }
        return plaintext.toString();
    }

    public static void main(String[] args) {
        String message = "WELCOMETOTHENEXTLEVEL"; // [cite: 305]
        int rails = 3;
        String encrypted = encrypt(message, rails);
        System.out.println("Encrypted: " + encrypted); // [cite: 309]
        System.out.println("Decrypted: " + decrypt(encrypted, rails)); // [cite: 311]
    }
}

// compile : javac RailFenceCipher.java
// run : java RailFenceCipher