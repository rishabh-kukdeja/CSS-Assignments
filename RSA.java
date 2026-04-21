import java.math.BigInteger;
import java.security.SecureRandom;

public class RSA {
    private BigInteger n, e, d;
    private int bitLength = 1024; // [cite: 569]

    public RSA() {
        SecureRandom random = new SecureRandom(); // [cite: 572]
        BigInteger p = BigInteger.probablePrime(bitLength / 2, random); // [cite: 573]
        BigInteger q = BigInteger.probablePrime(bitLength / 2, random); // [cite: 574]
        n = p.multiply(q); // [cite: 578]
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE)); // [cite: 580]
        e = new BigInteger("65537"); // [cite: 581]
        d = e.modInverse(phi); // [cite: 586]
    }

    public BigInteger encrypt(BigInteger message) { return message.modPow(e, n); } // [cite: 588]
    public BigInteger decrypt(BigInteger ciphertext) { return ciphertext.modPow(d, n); } // [cite: 590]

    public static void main(String[] args) {
        RSA rsa = new RSA();
        String originalMessage = "HELLO"; // [cite: 615]
        BigInteger messageBigInt = new BigInteger(originalMessage.getBytes()); // [cite: 617]
        BigInteger encrypted = rsa.encrypt(messageBigInt);
        System.out.println("Encrypted Ciphertext: " + encrypted); // [cite: 623]
        System.out.println("Decrypted Message: " + new String(rsa.decrypt(encrypted).toByteArray())); // [cite: 630]
    }
}

// compile : javac RSA.java
// run : java RSA