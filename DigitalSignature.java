import java.security.*;
import java.util.Base64;

public class DigitalSignature {
    public static void main(String[] args) throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA"); // [cite: 662]
        keyGen.initialize(2048); // [cite: 663]
        KeyPair keyPair = keyGen.generateKeyPair(); // [cite: 664]

        String message = "The contract is approved, and the amount is $5000."; // [cite: 690-691]
        
        Signature signature = Signature.getInstance("SHA256withRSA"); // [cite: 668]
        signature.initSign(keyPair.getPrivate()); // [cite: 669]
        signature.update(message.getBytes()); // [cite: 670]
        byte[] signatureBytes = signature.sign(); // [cite: 671]

        System.out.println("Signature: " + Base64.getEncoder().encodeToString(signatureBytes)); // [cite: 698-699]

        signature.initVerify(keyPair.getPublic()); // [cite: 677]
        signature.update(message.getBytes()); // [cite: 678]
        System.out.println("Verification Result: " + signature.verify(signatureBytes)); // [cite: 704]
    }
}

// compile : javac DigitalSignature.java
// run : java DigitalSignature