import java.io.*;
import java.security.*;
import java.util.Base64;

public class RSAKeyGenDemo {
    public static void savePemKey(String fileName, String header, byte[] encoded) throws IOException {
        String base64 = Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(encoded);
        try (PrintWriter out = new PrintWriter(fileName)) {
            out.println("-----BEGIN " + header + "-----");
            out.println(base64);
            out.println("-----END " + header + "-----");
        }
    }

    public static void main(String[] args) throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair pair = keyGen.generateKeyPair();
        savePemKey("public_key.pem", "PUBLIC KEY", pair.getPublic().getEncoded());
        savePemKey("private_key.pem", "PRIVATE KEY", pair.getPrivate().getEncoded());
        System.out.println("RSA-2048 Key Pair successfully saved to public_key.pem and private_key.pem.");
    }
}
