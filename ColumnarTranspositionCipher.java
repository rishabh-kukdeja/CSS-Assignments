import java.util.Arrays;

public class ColumnarTranspositionCipher {
    private static class KeyOrder implements Comparable<KeyOrder> {
        char character;
        int originalIndex;
        KeyOrder(char character, int originalIndex) {
            this.character = character;
            this.originalIndex = originalIndex;
        }
        public int compareTo(KeyOrder other) {
            return Character.compare(this.character, other.character); // [cite: 339]
        }
    }

    public static String encrypt(String plaintext, String key) {
        String cleanP = plaintext.toUpperCase().replaceAll("[^A-Z]", ""); // [cite: 343]
        int keyLen = key.length();
        int rows = (int) Math.ceil((double) cleanP.length() / keyLen); // [cite: 357]
        char[][] matrix = new char[rows][keyLen];
        
        int charIdx = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < keyLen; c++) {
                if (charIdx < cleanP.length()) matrix[r][c] = cleanP.charAt(charIdx++); // [cite: 363]
                else matrix[r][c] = 'X'; // [cite: 364]
            }
        }

        KeyOrder[] orders = new KeyOrder[keyLen];
        for (int i = 0; i < keyLen; i++) orders[i] = new KeyOrder(key.charAt(i), i); // [cite: 348]
        Arrays.sort(orders); // [cite: 349]

        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < keyLen; i++) {
            int col = orders[i].originalIndex; // [cite: 370]
            for (int r = 0; r < rows; r++) ciphertext.append(matrix[r][col]); // [cite: 372]
        }
        return ciphertext.toString();
    }

    public static void main(String[] args) {
        String key = "HACK"; // [cite: 440]
        String message = "TRANSPORTATION"; // [cite: 441]
        System.out.println("Encrypted: " + encrypt(message, key)); // [cite: 450]
    }
}

// compile : javac ColumnarTranspositionCipher.java
// run : java ColumnarTranspositionCipher