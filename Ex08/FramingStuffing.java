public class FramingStuffing {
    public static String bitStuff(String data) {
        StringBuilder stuffed = new StringBuilder();
        int onesCount = 0;
        for (char bit : data.toCharArray()) {
            stuffed.append(bit);
            if (bit == '1') {
                onesCount++;
                if (onesCount == 5) {
                    stuffed.append('0');
                    onesCount = 0;
                }
            } else {
                onesCount = 0;
            }
        }
        return "01111110 " + stuffed + " 01111110";
    }

    public static String byteStuff(String payload, char flag, char esc) {
        StringBuilder framed = new StringBuilder().append(flag);
        for (char c : payload.toCharArray()) {
            if (c == flag || c == esc) {
                framed.append(esc);
            }
            framed.append(c);
        }
        return framed.append(flag).toString();
    }

    public static void main(String[] args) {
        String rawBits = "0111111011111010";
        System.out.println("Original Bits : " + rawBits);
        System.out.println("Bit Stuffed   : " + bitStuff(rawBits));
        String rawText = "HELLO$WORLD\\END";
        System.out.println("\nOriginal Text : " + rawText);
        System.out.println("Byte Stuffed  : " + byteStuff(rawText, '$', '\\'));
    }
}
