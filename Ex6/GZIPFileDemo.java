import java.io.*;
import java.util.zip.*;

public class GZIPFileDemo {
    public static void compressGzip(File source, File target) throws IOException {
        try (
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(target);
            GZIPOutputStream gzos = new GZIPOutputStream(fos)
        ) {
            byte[] buffer = new byte[4096];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                gzos.write(buffer, 0, len);
            }
        }
    }

    public static void decompressGzip(File source, File target) throws IOException {
        try (
            FileInputStream fis = new FileInputStream(source);
            GZIPInputStream gzis = new GZIPInputStream(fis);
            FileOutputStream fos = new FileOutputStream(target)
        ) {
            byte[] buffer = new byte[4096];
            int len;
            while ((len = gzis.read(buffer)) > 0) {
                fos.write(buffer, 0, len);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        File original = new File("sample_data.txt");
        try (PrintWriter pw = new PrintWriter(original)) {
            for (int i = 0; i < 500; i++) {
                pw.println("Data Communication and Networks Lab GZIP Test Line " + i);
            }
        }
        File compressed = new File("sample_data.txt.gz");
        File decompressed = new File("restored_sample_data.txt");
        compressGzip(original, compressed);
        decompressGzip(compressed, decompressed);
        System.out.printf(
            "Original: %d bytes | Compressed: %d bytes | Ratio: %.2fx%n",
            original.length(), compressed.length(),
            (double) original.length() / compressed.length()
        );
    }
}
