import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class LANHostScanner {
    public static String getLocalSubnetPrefix() throws Exception {
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
        while (interfaces.hasMoreElements()) {
            NetworkInterface nif = interfaces.nextElement();
            if (!nif.isUp() || nif.isLoopback()) continue;
            Enumeration<InetAddress> addresses = nif.getInetAddresses();
            while (addresses.hasMoreElements()) {
                InetAddress addr = addresses.nextElement();
                if (addr instanceof Inet4Address && addr.isSiteLocalAddress()) {
                    String ip = addr.getHostAddress();
                    return ip.substring(0, ip.lastIndexOf('.') + 1);
                }
            }
        }
        return "192.168.1.";
    }

    public static void main(String[] args) throws Exception {
        String subnet = getLocalSubnetPrefix();
        int timeoutMs = 300;
        System.out.println("Scanning Local Subnet: " + subnet + "1 to " + subnet + "254 ...");
        ExecutorService executor = Executors.newFixedThreadPool(50);
        Map<String, Future<Boolean>> futures = new LinkedHashMap<>();

        for (int i = 1; i <= 254; i++) {
            final String hostIp = subnet + i;
            futures.put(hostIp, executor.submit(() -> {
                InetAddress inet = InetAddress.getByName(hostIp);
                return inet.isReachable(timeoutMs);
            }));
        }

        List<String> activeHosts = new ArrayList<>();
        List<String> inactiveHosts = new ArrayList<>();
        for (Map.Entry<String, Future<Boolean>> entry : futures.entrySet()) {
            String ip = entry.getKey();
            if (entry.getValue().get()) {
                String hostName = InetAddress.getByName(ip).getHostName();
                activeHosts.add(ip + " (" + hostName + ")");
            } else {
                inactiveHosts.add(ip);
            }
        }
        executor.shutdown();

        System.out.println("\n=== ACTIVE LAN HOSTS (" + activeHosts.size() + ") ===");
        activeHosts.forEach(h -> System.out.println("[ONLINE]  " + h));
        System.out.println("\n=== INACTIVE / UNREACHABLE LAN HOSTS (" + inactiveHosts.size() + ") ===");
        System.out.println("Sample Inactive IPs: " + inactiveHosts.subList(0, Math.min(10, inactiveHosts.size())) + " ...");
    }
}
