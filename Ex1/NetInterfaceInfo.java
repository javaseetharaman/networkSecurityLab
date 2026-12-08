import java.net.*;
import java.util.*;

public class NetInterfaceInfo {
    public static void main(String[] args) throws SocketException {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface nif = interfaces.nextElement();
            if (!nif.isUp()) continue;
            System.out.println("Interface: " + nif.getName() + " (" + nif.getDisplayName() + ")");
            byte[] mac = nif.getHardwareAddress();
            if (mac != null) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < mac.length; i++) {
                    sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? ":" : ""));
                }
                System.out.println("  MAC Address: " + sb);
            }
            Enumeration<InetAddress> addresses = nif.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress addr = addresses.nextElement();
                System.out.println("  IP Address : " + addr.getHostAddress());
            }
        }
    }
}
