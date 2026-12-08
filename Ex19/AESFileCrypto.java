import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.SecureRandom;

public class AESFileCrypto {
    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        return keyGen.generateKey();
    }

    public static void encryptFile(File inputFile, File outputFile, SecretKey key) throws Exception {
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        try (
            FileOutputStream fos = new FileOutputStream(outputFile);
            FileInputStream fis = new FileInputStream(inputFile)
        ) {
            fos.write(iv);
            try (CipherOutputStream cos = new CipherOutputStream(fos, cipher)) {
                byte[] buffer = new byte[4096];
                int read;
                while ((read = fis.read(buffer)) != -1) {
                    cos.write(buffer, 0, read);
                }
            }
        }
    }

    public static void decryptFile(File encryptedFile, File decryptedFile, SecretKey key) throws Exception {
        try (FileInputStream fis = new FileInputStream(encryptedFile)) {
            byte[] iv = new byte[16];
            if (fis.read(iv) != 16) throw new IOException("Invalid IV header");
            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

            try (
                CipherInputStream cis = new CipherInputStream(fis, cipher);
                FileOutputStream fos = new FileOutputStream(decryptedFile)
            ) {
                byte[] buffer = new byte[4096];
                int read;
                while ((read = cis.read(buffer)) != -1) {
                    fos.write(buffer, 0, read);
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        File plain = new File("plaintext.txt");
        try (PrintWriter pw = new PrintWriter(plain)) {
            pw.println("Confidential Network Security Payload - Lab 19.");
        }
        File enc = new File("encrypted.dat");
        File dec = new File("decrypted.txt");
        SecretKey key = generateKey();
        encryptFile(plain, enc, key);
        System.out.println("Encrypted file created: " + enc.getName());
        decryptFile(enc, dec, key);
        System.out.println("Decrypted file created: " + dec.getName());
    }
}
