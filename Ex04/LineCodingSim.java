import java.util.Scanner;

public class LineCodingSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary bit stream (e.g., 1011001): ");
        String bits = sc.nextLine().trim();
        StringBuilder nrzL = new StringBuilder();
        StringBuilder manchester = new StringBuilder();

        for (char bit : bits.toCharArray()) {
            if (bit == '1') {
                nrzL.append("[+V] ");
                manchester.append("[-V -> +V] ");
            } else if (bit == '0') {
                nrzL.append("[-V] ");
                manchester.append("[+V -> -V] ");
            } else {
                System.err.println("Invalid character detected: '" + bit + "'. Enter only 0s and 1s.");
                sc.close();
                return;
            }
        }
        System.out.println("\n=== Digital Line Coding Output ===");
        System.out.println("Input Bits : " + bits);
        System.out.println("NRZ-L      : " + nrzL);
        System.out.println("Manchester : " + manchester);
        sc.close();
    }
}
