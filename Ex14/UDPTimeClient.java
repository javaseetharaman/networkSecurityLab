import java.net.*;

public class UDPTimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(3000);
        byte[] reqData = "TIME_REQ".getBytes();
        long start = System.nanoTime();
        socket.send(new DatagramPacket(reqData, reqData.length, InetAddress.getByName("127.0.0.1"), 6002));
        byte[] respBuf = new byte[1024];
        DatagramPacket resp = new DatagramPacket(respBuf, respBuf.length);
        socket.receive(resp);
        long rttMicros = (System.nanoTime() - start) / 1000;
        System.out.println("Server Timestamp: " + new String(resp.getData(), 0, resp.getLength()));
        System.out.println("Round-Trip Time (RTT): " + rttMicros + " us");
        socket.close();
    }
}
