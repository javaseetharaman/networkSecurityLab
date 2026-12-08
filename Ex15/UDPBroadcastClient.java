import java.net.*;

public class UDPBroadcastClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(null);
        socket.setReuseAddress(true);
        socket.bind(new InetSocketAddress(6001));
        byte[] buffer = new byte[1024];
        System.out.println("Listening for UDP Broadcasts on port 6001...");
        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            String received = new String(packet.getData(), 0, packet.getLength());
            System.out.println("From " + packet.getAddress() + " -> " + received);
        }
    }
}
