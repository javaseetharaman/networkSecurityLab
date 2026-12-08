public class RLECompression {
    public static String compress(String input) {
        StringBuilder encoded = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            char ch = input.charAt(i);
            int count = 1;
            while (i + 1 < input.length() && input.charAt(i + 1) == ch) {
                count++;
                i++;
            }
            encoded.append(ch).append(count);
            i++;
        }
        return encoded.toString();
    }

    public static String decompress(String encoded) {
        StringBuilder decoded = new StringBuilder();
        for (int i = 0; i < encoded.length(); i += 2) {
            char ch = encoded.charAt(i);
            int count = Character.getNumericValue(encoded.charAt(i + 1));
            for (int j = 0; j < count; j++) {
                decoded.append(ch);
            }
        }
        return decoded.toString();
    }

    public static void main(String[] args) {
        String data = "AAAAABBBCCCCCCDD";
        String comp = compress(data);
        System.out.println("Original    : " + data + " (Length: " + data.length() + ")");
        System.out.println("Compressed  : " + comp + " (Length: " + comp.length() + ")");
        System.out.println("Decompressed: " + decompress(comp));
    }
}
