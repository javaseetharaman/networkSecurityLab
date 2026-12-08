import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {
    public static void main(String[] args) throws IOException {
        try (
            Socket socket = new Socket("127.0.0.1", 5000);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to Server. Type messages (type BYE to quit):");
            while (true) {
                String input = scanner.nextLine();
                out.println(input);
                if ("BYE".equalsIgnoreCase(input.trim())) break;
                System.out.println(in.readLine());
            }
        }
    }
}
