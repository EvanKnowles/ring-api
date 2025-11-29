package com.ring;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/**
 * A client for fetching snapshots from a Ring camera.
 * <p>
 * This class provides a simple way to retrieve a snapshot image from a specified
 * Ring camera. It is a client for the snapshot functionality of the Ring API and
 * does not handle real-time motion event subscriptions.
 */
public class RingSnapshotClient {
    private final RingRestClient restClient;

    /**
     * Constructs a new RingSnapshotClient with the given REST client.
     *
     * @param restClient The REST client to use for API requests.
     */
    public RingSnapshotClient(RingRestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Asynchronously fetches a snapshot from the specified camera.
     *
     * @param camera The camera to get a snapshot from.
     * @return A CompletableFuture that will contain the snapshot image as a byte array.
     */
    public CompletableFuture<byte[]> getSnapshot(Camera camera) {
        System.out.println("Requesting snapshot for camera " + camera.getName() + " (ID: " + camera.getId() + ")");
        String url = "https://app-snaps.ring.com/snapshots/next/" + camera.getId();
        return restClient.get(url);
    }

    public static void main(String[] args) {
        // IMPORTANT: Replace with your actual Ring API authentication token and camera ID.
        String authToken = "YOUR_RING_AUTH_TOKEN";
        String cameraId = "YOUR_CAMERA_ID";

        RingRestClient restClient = new RingRestClient(authToken);
        RingSnapshotClient client = new RingSnapshotClient(restClient);
        Camera camera = new Camera(cameraId, "Front Door");

        System.out.println("Attempting to fetch snapshot for camera: " + camera.getName());
        client.getSnapshot(camera)
            .thenAccept(snapshot -> {
                System.out.println("Snapshot received successfully, size: " + snapshot.length + " bytes");
                // In a real application, you would save the snapshot to a file,
                // e.g., using java.nio.file.Files.write()
            })
            .exceptionally(ex -> {
                System.err.println("Failed to get snapshot: " + ex.getMessage());
                return null;
            })
            .join(); // Wait for the async operation to complete for this demonstration.
    }
}
