package com.ring;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class RingRestClient {
    private final String authToken;
    private final HttpClient httpClient;

    public RingRestClient(String authToken) {
        this.authToken = authToken;
        this.httpClient = HttpClient.newHttpClient();
    }

    public CompletableFuture<byte[]> get(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + authToken)
                .header("Accept", "image/jpeg")
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray())
                .thenCompose(response -> {
                    if (response.statusCode() != 200) {
                        return CompletableFuture.failedFuture(new RuntimeException("HTTP request failed with status code " + response.statusCode()));
                    }
                    return CompletableFuture.completedFuture(response.body());
                });
    }

    public void subscribeToMotionEvents(Consumer<String> onMotion) {
        // In a real implementation, this method would establish a persistent connection
        // (e.g., WebSocket, MQTT, or long-polling) to the Ring API to receive push notifications.
        // For this example, we'll just print a message.
        System.out.println("Subscribed to motion events. (This is a placeholder and does not connect to a real service)");
    }
}
