import java.net.*;

public class UDPBroadcastServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        socket.setBroadcast(true);
        InetAddress broadcastAddr = InetAddress.getByName("255.255.255.255");
        int seq = 1;
        System.out.println("Broadcasting packets to 255.255.255.255:6001...");
        while (true) {
            String message = "BEACON_PKT #" + seq++;
            byte[] buffer = message.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, broadcastAddr, 6001);
            socket.send(packet);
            System.out.println("Sent: " + message);
            Thread.sleep(2000);
        }
    }
}
