import java.util.zip.CRC32;

public class CRC32Verifier {
    public static long calculateCRC(byte[] data) {
        CRC32 crc = new CRC32();
        crc.update(data);
        return crc.getValue();
    }

    public static void main(String[] args) {
        byte[] originalFrame = "FramePayload_Unit3".getBytes();
        long senderCRC = calculateCRC(originalFrame);
        System.out.printf("Transmitted CRC-32: 0x%08X%n", senderCRC);

        byte[] corruptedFrame = originalFrame.clone();
        corruptedFrame[5] ^= 0x01;

        long receiverCRC = calculateCRC(corruptedFrame);
        System.out.printf("Received CRC-32   : 0x%08X%n", receiverCRC);
        System.out.println("Frame Integrity   : " + (senderCRC == receiverCRC ? "VALID" : "CORRUPTED (DISCARD)"));
    }
}
