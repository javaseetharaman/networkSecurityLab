import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.*;
import java.util.zip.GZIPOutputStream;

public class SecureCompressedServer {
    private static final byte[] KEY_BYTES = "SecNetLab2026Key".getBytes(StandardCharsets.UTF_8);

    public static void main(String[] args) throws Exception {
        String reportContent = "TOP SECRET NETWORK REPORT:\nAll nodes operational.\nEnd of transmission.";
        Files.write(new File("secret_report.txt").toPath(), reportContent.getBytes(StandardCharsets.UTF_8));
        ServerSocket serverSocket = new ServerSocket(5050);
        System.out.println("Secure Compressed File Server listening on port 5050...");

        while (true) {
            try (
                Socket socket = serverSocket.accept();
                DataInputStream dis = new DataInputStream(socket.getInputStream());
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream())
            ) {
                String requestedFile = dis.readUTF();
                File file = new File(requestedFile);
                if (!file.exists()) {
                    dos.writeBoolean(false);
                    continue;
                }
                dos.writeBoolean(true);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                try (GZIPOutputStream gzos = new GZIPOutputStream(baos)) {
                    gzos.write(Files.readAllBytes(file.toPath()));
                }
                byte[] compressedData = baos.toByteArray();

                byte[] iv = new byte[16];
                new SecureRandom().nextBytes(iv);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(KEY_BYTES, "AES"), new IvParameterSpec(iv));
                byte[] encryptedPayload = cipher.doFinal(compressedData);

                dos.write(iv);
                dos.writeInt(encryptedPayload.length);
                dos.write(encryptedPayload);
                dos.flush();
                System.out.println("Sent encrypted-compressed file: " + requestedFile);
            }
        }
    }
}
