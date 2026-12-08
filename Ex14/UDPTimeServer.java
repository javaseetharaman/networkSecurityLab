import java.net.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class UDPTimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(6002);
        byte[] buf = new byte[1024];
        System.out.println("UDP Time Server active on port 6002...");
        while (true) {
            DatagramPacket req = new DatagramPacket(buf, buf.length);
            socket.receive(req);
            String timestamp = ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME);
            byte[] respBytes = timestamp.getBytes();
            socket.send(new DatagramPacket(respBytes, respBytes.length, req.getAddress(), req.getPort()));
        }
    }
}
