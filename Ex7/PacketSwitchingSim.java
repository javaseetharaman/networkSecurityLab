import java.util.*;

public class PacketSwitchingSim {
    static class Packet {
        private final int seqNo;
        private final String payload;
        private final boolean moreFragments;

        public Packet(int seqNo, String payload, boolean moreFragments) {
            this.seqNo = seqNo;
            this.payload = payload;
            this.moreFragments = moreFragments;
        }
        public int getSeqNo() { return seqNo; }
        public String getPayload() { return payload; }
        @Override
        public String toString() {
            return "Packet[seqNo=" + seqNo + ", payload=" + payload + ", moreFragments=" + moreFragments + "]";
        }
    }

    public static void main(String[] args) {
        String message = "DATA_COMMUNICATION_AND_NETWORKS_PACKET_SWITCHING";
        int mtu = 10;
        List<Packet> networkQueue = new ArrayList<>();
        int seq = 0;
        for (int i = 0; i < message.length(); i += mtu) {
            int end = Math.min(i + mtu, message.length());
            boolean mf = end < message.length();
            networkQueue.add(new Packet(seq++, message.substring(i, end), mf));
        }
        Collections.shuffle(networkQueue);
        System.out.println("Packets arriving at destination (Out-of-Order):");
        for (Packet p : networkQueue) {
            System.out.println(p);
        }
        networkQueue.sort(Comparator.comparingInt(Packet::getSeqNo));
        StringBuilder reassembled = new StringBuilder();
        for (Packet p : networkQueue) {
            reassembled.append(p.getPayload());
        }
        System.out.println("\nReassembled Message: " + reassembled);
    }
}
