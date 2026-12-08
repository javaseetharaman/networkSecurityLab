import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

public class DomainNavLinkChecker {
    public static String fetchHtml(String urlString, int timeoutMs) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (SecNetLab JDK8 LinkChecker)");
        conn.setConnectTimeout(timeoutMs);
        conn.setReadTimeout(timeoutMs);
        StringBuilder html = new StringBuilder();
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                html.append(line).append("\n");
            }
        } finally {
            conn.disconnect();
        }
        return html.toString();
    }

    public static void checkUrlStatus(String targetUrl, int timeoutMs) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(targetUrl).openConnection();
            conn.setRequestMethod("HEAD");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (SecNetLab JDK8 LinkChecker)");
            conn.setConnectTimeout(timeoutMs);
            conn.setReadTimeout(timeoutMs);
            int statusCode = conn.getResponseCode();
            if (statusCode == HttpURLConnection.HTTP_BAD_METHOD) {
                conn.disconnect();
                conn = (HttpURLConnection) new URL(targetUrl).openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(timeoutMs);
                conn.setReadTimeout(timeoutMs);
                statusCode = conn.getResponseCode();
            }
            if (statusCode >= 200 && statusCode < 400) {
                System.out.println("REACHABLE (HTTP " + statusCode + ")");
            } else {
                System.out.println("UNREACHABLE / ERROR (HTTP " + statusCode + ")");
            }
            conn.disconnect();
        } catch (SocketTimeoutException e) {
            System.out.println("TIMED OUT (Exceeded " + timeoutMs + " ms)");
        } catch (Exception e) {
            System.out.println("FAILED (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")");
        }
    }

    public static void main(String[] args) throws Exception {
        String baseUrlString = "https://www.google.com/";
        URL baseUrl = new URL(baseUrlString);
String targetDomain = baseUrl.getHost().replaceFirst("^www\\.", "");
        System.out.println("Fetching homepage from: " + baseUrlString + " ...");
        String htmlBody = fetchHtml(baseUrlString, 5000);

        Pattern linkPattern = Pattern.compile("<a\\s+[^>]*href=[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE);
        Matcher matcher = linkPattern.matcher(htmlBody);
        Set<String> navLinks = new LinkedHashSet<>();

        while (matcher.find() && navLinks.size() < 5) {
            String rawHref = matcher.group(1).trim();
            if (rawHref.contains("#")) rawHref = rawHref.substring(0, rawHref.indexOf('#'));
            if (rawHref.isEmpty() || rawHref.startsWith("mailto:") || rawHref.startsWith("tel:") || rawHref.startsWith("javascript:")) {
                continue;
            }
            try {
                URL resolvedUrl = new URL(baseUrl, rawHref);
                String fullUrl = resolvedUrl.toString();
                if (fullUrl.contains(targetDomain) && !fullUrl.equals(baseUrlString) && !fullUrl.equals(baseUrlString + "/")) {
                    navLinks.add(fullUrl);
                }
            } catch (MalformedURLException ignored) {}
        }

        System.out.println("\n=== Verifying Top " + navLinks.size() + " Navigation Links on " + targetDomain + " ===");

        int count = 1;
        for (String link : navLinks) {
            System.out.print(count++ + ". " + link + "  -->  ");
            checkUrlStatus(link, 4000);
        }
    }
}
