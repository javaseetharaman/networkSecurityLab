import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.zip.GZIPInputStream;

public class SecureCompressedClient {
    private static final byte[] KEY_BYTES = "SecNetLab2026Key".getBytes(StandardCharsets.UTF_8);

    public static void main(String[] args) throws Exception {
        try (
            Socket socket = new Socket("127.0.0.1", 5050);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            DataInputStream dis = new DataInputStream(socket.getInputStream())
        ) {
            String targetFile = "secret_report.txt";
            dos.writeUTF(targetFile);
            if (!dis.readBoolean()) {
                System.out.println("Server Error: File not found.");
                return;
            }
            byte[] iv = new byte[16];
            dis.readFully(iv);
            int length = dis.readInt();
            byte[] encryptedPayload = new byte[length];
            dis.readFully(encryptedPayload);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(KEY_BYTES, "AES"), new IvParameterSpec(iv));
            byte[] compressedData = cipher.doFinal(encryptedPayload);

            ByteArrayOutputStream decompressedOut = new ByteArrayOutputStream();
            try (GZIPInputStream gzis = new GZIPInputStream(new ByteArrayInputStream(compressedData))) {
                byte[] buf = new byte[1024];
                int r;
                while ((r = gzis.read(buf)) != -1) {
                    decompressedOut.write(buf, 0, r);
                }
            }
            byte[] plainBytes = decompressedOut.toByteArray();
            Files.write(new File("client_" + targetFile).toPath(), plainBytes);
            System.out.println("--- Decrypted & Decompressed Content ---");
            System.out.println(new String(plainBytes, StandardCharsets.UTF_8));
        }
    }
}
