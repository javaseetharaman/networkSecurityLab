import java.net.*;
import java.util.*;

public class URLHeaderInspector {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.google.com/");
        System.out.println("=== URL Component Breakdown ===");
        System.out.println("Protocol     : " + url.getProtocol());
        System.out.println("Host         : " + url.getHost());
        System.out.println("Explicit Port: " + url.getPort());
        System.out.println("Default Port : " + url.getDefaultPort());
        System.out.println("Path         : " + url.getPath());
        System.out.println("Query        : " + url.getQuery());

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("HEAD");
        conn.setConnectTimeout(5000);
        System.out.println("\nHTTP Response Code: " + conn.getResponseCode());
        System.out.println("=== HTTP Response Headers ===");
        for (Map.Entry<String, List<String>> header : conn.getHeaderFields().entrySet()) {
            System.out.println(header.getKey() + ": " + header.getValue());
        }
        conn.disconnect();
    }
}
