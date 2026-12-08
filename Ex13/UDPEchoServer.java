import java.net.*;

public class UDPEchoServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(6000);
        byte[] buffer = new byte[1024];
        System.out.println("UDP Echo Server running on port 6000...");
        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);
            String msg = new String(request.getData(), 0, request.getLength());
            System.out.println("Client [" + request.getAddress() + ":" + request.getPort() + "]: " + msg);
            byte[] replyBytes = ("ECHO: " + msg).getBytes();
            DatagramPacket reply = new DatagramPacket(
                replyBytes, replyBytes.length, request.getAddress(), request.getPort()
            );
            socket.send(reply);
        }
    }
}
