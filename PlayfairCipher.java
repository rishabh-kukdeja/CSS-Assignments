public class PlayfairCipher {
    private char[][] keyMatrix = new char[5][5]; // [cite: 64]
    private String key;

    public PlayfairCipher(String key) {
        this.key = key;
        createPlayfairMatrix(); // [cite: 117]
    }

    private void createPlayfairMatrix() {
        String keyUpper = key.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I'); // [cite: 67-68]
        String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ"; // [cite: 69]
        StringBuilder uniqueKey = new StringBuilder();

        for (char c : (keyUpper + alphabet).toCharArray()) {
            if (uniqueKey.indexOf(String.valueOf(c)) == -1) {
                uniqueKey.append(c); // [cite: 73-74]
            }
        }
        for (int i = 0; i < 25; i++) {
            keyMatrix[i / 5][i % 5] = uniqueKey.charAt(i); // [cite: 83-86]
        }
    }

    private int[] getCharLocation(char c) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyMatrix[i][j] == c) return new int[]{i, j}; // [cite: 89-94]
            }
        }
        return new int[]{-1, -1};
    }

    private String preparePlaintext(String plaintext) {
        String cleanText = plaintext.toUpperCase().replaceAll("[^A-Z]", "").replace('J', 'I'); // [cite: 100-101]
        StringBuilder preparedText = new StringBuilder();
        for (int i = 0; i < cleanText.length(); i++) {
            preparedText.append(cleanText.charAt(i));
            if (i < cleanText.length() - 1 && cleanText.charAt(i) == cleanText.charAt(i + 1)) {
                preparedText.append('X'); // [cite: 105-106]
            }
        }
        if (preparedText.length() % 2 != 0) preparedText.append('X'); // [cite: 111-113]
        return preparedText.toString();
    }

    public String encrypt(String plaintext) {
        String preparedText = preparePlaintext(plaintext);
        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < preparedText.length(); i += 2) {
            int[] loc1 = getCharLocation(preparedText.charAt(i));
            int[] loc2 = getCharLocation(preparedText.charAt(i + 1));
            int r1 = loc1[0], c1 = loc1[1], r2 = loc2[0], c2 = loc2[1];

            if (r1 == r2) {
                ciphertext.append(keyMatrix[r1][(c1 + 1) % 5]).append(keyMatrix[r2][(c2 + 1) % 5]); // [cite: 130-135]
            } else if (c1 == c2) {
                ciphertext.append(keyMatrix[(r1 + 1) % 5][c1]).append(keyMatrix[(r2 + 1) % 5][c2]); // [cite: 138-139]
            } else {
                ciphertext.append(keyMatrix[r1][c2]).append(keyMatrix[r2][c1]); // [cite: 141-142]
            }
        }
        return ciphertext.toString();
    }

    public String decrypt(String ciphertext) {
        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i += 2) {
            int[] loc1 = getCharLocation(ciphertext.charAt(i));
            int[] loc2 = getCharLocation(ciphertext.charAt(i + 1));
            int r1 = loc1[0], c1 = loc1[1], r2 = loc2[0], c2 = loc2[1];

            if (r1 == r2) {
                plaintext.append(keyMatrix[r1][(c1 + 4) % 5]).append(keyMatrix[r2][(c2 + 4) % 5]); // [cite: 152-159]
            } else if (c1 == c2) {
                plaintext.append(keyMatrix[(r1 + 4) % 5][c1]).append(keyMatrix[(r2 + 4) % 5][c2]); // [cite: 161-165]
            } else {
                plaintext.append(keyMatrix[r1][c2]).append(keyMatrix[r2][c1]); // [cite: 167-168]
            }
        }
        return plaintext.toString();
    }

    public static void main(String[] args) {
        PlayfairCipher cipher = new PlayfairCipher("EXAMPLEKEY"); // [cite: 174]
        String message = "Hide the gold in the tree stump"; // [cite: 175]
        String encrypted = cipher.encrypt(message);
        System.out.println("Encrypted Message: " + encrypted); // [cite: 182]
        System.out.println("Decrypted Message: " + cipher.decrypt(encrypted)); // [cite: 184]
    }
}

// compile : javac PlayfairCipher.java
// run : java PlayfairCipher