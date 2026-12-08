import java.net.*;
import java.util.Scanner;

public class DNSLookupTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Domain Name or IP Address: ");
        String input = sc.nextLine().trim();
        try {
            InetAddress[] addresses = InetAddress.getAllByName(input);
            for (InetAddress addr : addresses) {
                System.out.println("Host Name     : " + addr.getHostName());
                System.out.println("Canonical Name: " + addr.getCanonicalHostName());
                System.out.println("IP Address    : " + addr.getHostAddress());
                System.out.println("Reachable (2s): " + addr.isReachable(2000));
                System.out.println("-----------------------------------");
            }
        } catch (Exception e) {
            System.err.println("DNS Resolution Failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
