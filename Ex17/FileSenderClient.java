import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileSenderClient {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file path to send: ");
        File file = new File(sc.nextLine());
        if (!file.exists()) {
            System.out.println("File not found.");
            sc.close();
            return;
        }
        try (
            Socket socket = new Socket("127.0.0.1", 5001);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            FileInputStream fis = new FileInputStream(file)
        ) {
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());
            byte[] buffer = new byte[4096];
            int read;
            while ((read = fis.read(buffer)) > 0) {
                dos.write(buffer, 0, read);
            }
            dos.flush();
            System.out.println("File transmitted successfully.");
        }
        sc.close();
    }
}
