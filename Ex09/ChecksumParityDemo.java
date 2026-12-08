public class ChecksumParityDemo {
    public static char computeEvenParity(String bits) {
        long ones = bits.chars().filter(c -> c == '1').count();
        return (ones % 2 == 0) ? '0' : '1';
    }

    public static int computeInternetChecksum(byte[] data) {
        int sum = 0;
        for (int i = 0; i < data.length; i += 2) {
            int word = ((data[i] & 0xFF) << 8) + ((i + 1 < data.length) ? (data[i + 1] & 0xFF) : 0);
            sum += word;
            if ((sum & 0xFFFF0000) != 0) {
                sum = (sum & 0xFFFF) + 1;
            }
        }
        return ~sum & 0xFFFF;
    }

    public static void main(String[] args) {
        String frame = "1011001";
        System.out.println("Data: " + frame + " | Even Parity Bit: " + computeEvenParity(frame));
        byte[] packet = "NetworkPacket".getBytes();
        int checksum = computeInternetChecksum(packet);
        System.out.printf("16-bit Internet Checksum: 0x%04X%n", checksum);
    }
}
