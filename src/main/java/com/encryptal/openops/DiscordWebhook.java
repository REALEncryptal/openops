package com.encryptal.openops;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DiscordWebhook {
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "OpenOPs-Webhook");
        t.setDaemon(true);
        return t;
    });

    public static void send(String playerName, String command, String dimension) {
        String webhookUrl = Config.WEBHOOK_URL.get();
        if (webhookUrl == null || webhookUrl.isEmpty()) {
            return;
        }

        String timestamp = Instant.now().toString();
        String json = buildPayload(playerName, command, dimension, timestamp);

        EXECUTOR.submit(() -> {
            try {
                HttpURLConnection connection = (HttpURLConnection) URI.create(webhookUrl).toURL().openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setDoOutput(true);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                try (OutputStream os = connection.getOutputStream()) {
                    os.write(json.getBytes(StandardCharsets.UTF_8));
                }

                int responseCode = connection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    OpenOPs.LOGGER.warn("Discord webhook returned HTTP {}", responseCode);
                }

                connection.disconnect();
            } catch (Exception e) {
                OpenOPs.LOGGER.warn("Failed to send Discord webhook: {}", e.getMessage());
            }
        });
    }

    private static String buildPayload(String playerName, String command, String dimension, String timestamp) {
        return """
                {
                  "embeds": [{
                    "title": "Operator Command Executed",
                    "color": 16744448,
                    "fields": [
                      {"name": "Player", "value": "%s", "inline": true},
                      {"name": "Command", "value": "`/%s`", "inline": false},
                      {"name": "Dimension", "value": "%s", "inline": true},
                      {"name": "Timestamp", "value": "%s", "inline": true}
                    ]
                  }]
                }""".formatted(
                escapeJson(playerName),
                escapeJson(command),
                escapeJson(dimension),
                escapeJson(timestamp)
        );
    }

    private static String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
}
