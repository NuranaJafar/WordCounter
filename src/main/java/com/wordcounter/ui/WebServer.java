package com.wordcounter.ui;

import com.wordcounter.models.WordCountResult;
import com.wordcounter.services.AnalysisService;
import com.wordcounter.services.ReportService;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Minimal embedded web server for web-based interaction.
 */
public class WebServer {
    private static final int DEFAULT_PORT = 8080;
    private final AnalysisService analysisService;
    private final ReportService reportService;

    public WebServer() {
        this.analysisService = new AnalysisService();
        this.reportService = new ReportService();
    }

    public void start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new RootHandler());
        server.createContext("/analyze", new AnalyzeHandler());
        server.createContext("/report", new ReportHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Web server started at http://localhost:" + port);
        System.out.println("Open the link in your browser to use the web UI.");
    }

    private class RootHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String body = "<header>"
                + "<h1>Word Counter</h1>"
                + "<p>Analyze text quickly or generate a report file.&nbsp;Use the form below.</p>"
                + "</header>"
                + "<section class='card'>"
                + "<h2>Quick Analysis</h2>"
                + "<form method='post' action='/analyze'>"
                + "<label>Text to analyze:<br><textarea name='text' rows='6' placeholder='Paste text here...'></textarea></label>"
                + "<label>Or provide a file path:<input name='filePath' type='text' placeholder='examples/sample.txt'></input></label>"
                + "<button type='submit'>Analyze</button>"
                + "</form>"
                + "</section>"
                + "<section class='card'>"
                + "<h2>Generate Report</h2>"
                + "<form method='post' action='/report'>"
                + "<label>Text to analyze:<br><textarea name='text' rows='4' placeholder='Paste text here...'></textarea></label>"
                + "<label>Or file path:<input name='filePath' type='text' placeholder='examples/sample.txt'></input></label>"
                + "<label>Report output path:<input name='outputPath' type='text' placeholder='output/reports/report.txt'></input></label>"
                + "<button type='submit'>Generate Report</button>"
                + "</form>"
                + "</section>"
                + "<footer>" +
                "<p style='font-size:0.9rem;color:#666;'>Tip: Use the example file path <code>examples/sample.txt</code>.</p>" +
                "</footer>";

            sendResponse(exchange, 200, pageTemplate("Word Counter", body));
        }
    }

    private class AnalyzeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "Method Not Allowed");
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> params = parseForm(body);
            String text = params.getOrDefault("text", "");
            String filePath = params.getOrDefault("filePath", "");

            WordCountResult result;
            if (!filePath.isBlank()) {
                try {
                    result = analysisService.analyzeFile(filePath);
                } catch (Exception e) {
                    sendResponse(exchange, 200, formatHtml("Error reading file: " + e.getMessage()));
                    return;
                }
            } else {
                result = analysisService.analyzeText(text);
            }

            sendResponse(exchange, 200, renderResult(result));
        }
    }

    private class ReportHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendResponse(exchange, 405, "Method Not Allowed");
                return;
            }

            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> params = parseForm(body);
            String text = params.getOrDefault("text", "");
            String filePath = params.getOrDefault("filePath", "");
            String outputPath = params.getOrDefault("outputPath", "output/reports/auto_report.txt");

            WordCountResult result;
            if (!filePath.isBlank()) {
                try {
                    result = analysisService.analyzeFile(filePath);
                } catch (Exception e) {
                    sendResponse(exchange, 200, formatHtml("Error reading file: " + e.getMessage()));
                    return;
                }
            } else {
                result = analysisService.analyzeText(text);
            }

            try {
                reportService.saveReportToFile(result, outputPath);
                sendResponse(exchange, 200, formatHtml("Report saved to <strong>" + outputPath + "</strong>"));
            } catch (Exception e) {
                sendResponse(exchange, 200, formatHtml("Error saving report: " + e.getMessage()));
            }
        }
    }

    private Map<String, String> parseForm(String body) {
        Map<String, String> result = new HashMap<>();
        if (body == null || body.isBlank()) {
            return result;
        }

        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            if (parts.length == 2) {
                String key = urlDecode(parts[0]);
                String value = urlDecode(parts[1]);
                result.put(key, value);
            }
        }
        return result;
    }

    private String urlDecode(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return value;
        }
    }

    private String pageTemplate(String title, String bodyHtml) {
        String styles = "body { font-family: system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif; margin: 0; padding: 0; background: #f6f8fb; color: #1d1f21; }"
            + "header { padding: 2rem 1.5rem 1rem; background: linear-gradient(135deg, #4361ee 0%, #3a0ca3 100%); color: white; text-align: center; }"
            + "main { max-width: 900px; margin: 1.5rem auto; padding: 0 1.5rem; }"
            + ".card { background: white; border-radius: 14px; box-shadow: 0 10px 25px rgba(17, 17, 26, 0.08); padding: 1.5rem; margin-bottom: 1.5rem; }"
            + ".card h2 { margin-top: 0; }"
            + "label { display: block; margin-bottom: 1rem; font-weight: 600; }"
            + "textarea, input[type=text] { width: 100%; padding: 0.8rem 0.9rem; border-radius: 10px; border: 1px solid #dfe3ea; font-size: 1rem; }"
            + "textarea { resize: vertical; }"
            + "button { background: #4361ee; color: white; border: none; padding: 0.85rem 1.2rem; border-radius: 10px; cursor: pointer; font-size: 1rem; }"
            + "button:hover { filter: brightness(1.05); }"
            + ".result-table { width: 100%; border-collapse: collapse; margin-top: 1rem; }"
            + ".result-table th, .result-table td { padding: 0.65rem 0.8rem; border-bottom: 1px solid #e3e8ef; }"
            + ".result-table th { text-align: left; color: #2f2f2f; }"
            + ".cta { text-align: right; margin-top: 1.5rem; }"
            + ".cta a { color: #4361ee; text-decoration: none; font-weight: 600; }"
            + "footer { text-align: center; padding: 1.5rem 0; color: #6b7280; font-size: 0.9rem; }";

        return "<!DOCTYPE html>" +
            "<html lang='en'>" +
            "<head>" +
            "<meta charset='UTF-8'>" +
            "<meta name='viewport' content='width=device-width,initial-scale=1'>" +
            "<title>" + title + "</title>" +
            "<style>" + styles + "</style>" +
            "</head>" +
            "<body>" +
            bodyHtml +
            "<footer>Built with Java and a tiny embedded web server.</footer>" +
            "</body></html>";
    }

    private String formatHtml(String bodyHtml) {
        String body = "<main class='card'>" +
            "<p>" + bodyHtml + "</p>" +
            "<div class='cta'><a href='/'>Back to home</a></div>" +
            "</main>";
        return pageTemplate("Word Counter", body);
    }

    private String renderResult(WordCountResult result) {
        StringBuilder table = new StringBuilder();
        table.append("<table class='result-table'>");
        table.append("<thead><tr><th>Word</th><th>Count</th></tr></thead>");
        table.append("<tbody>");
        result.getWordFrequency().entrySet().stream()
            .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
            .limit(20)
            .forEach(entry -> table.append("<tr><td>" + entry.getKey() + "</td><td>" + entry.getValue() + "</td></tr>"));
        table.append("</tbody></table>");

        String body = "<main>"
            + "<section class='card'>"
            + "<h1>Analysis Result</h1>"
            + "<p><strong>Total Words:</strong> " + result.getTotalWords() + "</p>"
            + "<p><strong>Unique Words:</strong> " + result.getUniqueWords() + "</p>"
            + "<p><strong>Total Characters:</strong> " + result.getTotalCharacters() + "</p>"
            + "<h2>Top Words</h2>"
            + table.toString()
            + "<div class='cta'><a href='/'>Back</a></div>"
            + "</section>"
            + "</main>";

        return pageTemplate("Analysis Result", body);
    }

    private void sendResponse(HttpExchange exchange, int status, String html) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
