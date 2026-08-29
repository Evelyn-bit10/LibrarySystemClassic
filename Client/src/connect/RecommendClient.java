package connect;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class RecommendClient {

    private static final String API_URL = "http://localhost:5000/recommend?keyword=";

    public static class RecommendResult {
        public String name;
        public String author;
        public double price;
        public double score;

        public RecommendResult(String name, String author, double price, double score) {
            this.name = name;
            this.author = author;
            this.price = price;
            this.score = score;
        }
    }

    public static List<RecommendResult> recommend(String keyword) {
        List<RecommendResult> results = new ArrayList<>();
        try {
            String encodedKeyword = java.net.URLEncoder.encode(keyword, "UTF-8");
            String url = API_URL + encodedKeyword;
            HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(5)).GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                System.err.println("API status: " + response.statusCode());
                return results;
            }
            String body = response.body();
            System.out.println("RAW JSON: " + body);
            results = parseJson(body);
        } catch (java.net.ConnectException e) {
            System.err.println("Cannot connect to Python API! Start with: python api_service.py");
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
        return results;
    }

    private static List<RecommendResult> parseJson(String json) {
        List<RecommendResult> results = new ArrayList<>();
        int idx = json.indexOf("\"results\"");
        if (idx == -1) return results;
        int arrStart = json.indexOf(91, idx); // '['
        int arrEnd = json.lastIndexOf(93);    // ']'
        if (arrStart == -1 || arrEnd == -1) return results;
        String content = json.substring(arrStart + 1, arrEnd);
        
        int pos = 0;
        while (pos < content.length()) {
            int os = content.indexOf(123, pos);  // '{'
            int oe = content.indexOf(125, os);   // '}'
            if (os == -1 || oe == -1) break;
            String obj = content.substring(os, oe + 1);
            pos = oe + 1;
            
            String name = extractStr(obj, "name");
            String author = extractStr(obj, "author");
            double price = extractNum(obj, "price");
            double score = extractNum(obj, "score");
            System.out.println("  >> name=[" + name + "] author=[" + author + "] price=" + price + " score=" + score);
            results.add(new RecommendResult(name, author, price, score));
        }
        return results;
    }

    private static String extractStr(String json, String key) {
        String q = "\"" + key + "\"";
        int idx = json.indexOf(q);
        if (idx == -1) return "";
        int colon = json.indexOf(58, idx + q.length()); // ':'
        if (colon == -1) return "";
        int quote = json.indexOf(34, colon + 1); // '"'
        if (quote == -1) return "";
        int endQuote = json.indexOf(34, quote + 1);
        if (endQuote == -1) return "";
        return json.substring(quote + 1, endQuote);
    }

    private static double extractNum(String json, String key) {
        String q = "\"" + key + "\"";
        int idx = json.indexOf(q);
        if (idx == -1) return 0.0;
        int colon = json.indexOf(58, idx + q.length());
        if (colon == -1) return 0.0;
        int start = colon + 1;
        while (start < json.length() && json.charAt(start) == 32) start++; // skip spaces
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == 46 || json.charAt(end) == 45)) {
            end++;
        }
        if (end == start) return 0.0;
        try { return Double.parseDouble(json.substring(start, end)); }
        catch (NumberFormatException e) { return 0.0; }
    }
}