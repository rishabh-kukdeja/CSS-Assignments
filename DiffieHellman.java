import java.math.BigInteger;
import java.security.SecureRandom;

public class DiffieHellman {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        BigInteger p = BigInteger.probablePrime(2048, random); // [cite: 738]
        BigInteger g = BigInteger.valueOf(3); // [cite: 738]

        BigInteger privateKeyA = new BigInteger(2047, random); // [cite: 747]
        BigInteger publicKeyA = g.modPow(privateKeyA, p); // [cite: 749]

        BigInteger privateKeyB = new BigInteger(2047, random); // [cite: 758]
        BigInteger publicKeyB = g.modPow(privateKeyB, p); // [cite: 760]

        BigInteger sharedSecretA = publicKeyB.modPow(privateKeyA, p); // [cite: 769]
        BigInteger sharedSecretB = publicKeyA.modPow(privateKeyB, p); // [cite: 771]

        System.out.println("Secrets Match: " + sharedSecretA.equals(sharedSecretB)); // [cite: 779]
    }
}

// javac DiffieHellman.java
// java DiffieHellman