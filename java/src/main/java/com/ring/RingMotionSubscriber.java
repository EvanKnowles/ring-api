package com.ring;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;
import java.util.concurrent.SubmissionPublisher;
import java.util.function.Consumer;

public class RingMotionSubscriber {
    private final SubmissionPublisher<String> publisher;

    public RingMotionSubscriber() {
        this.publisher = new SubmissionPublisher<>();
    }

    public void onMotion(Consumer<String> consumer) {
        publisher.subscribe(new MotionEventSubscriber(consumer));
    }

    public CompletableFuture<byte[]> getSnapshot(Camera camera, Location location) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Getting snapshot for camera " + camera.getName() + " at location " + location.getName());
            // In a real implementation, you would make a network request to the Ring API to get the snapshot.
            // For this example, we'll just return a dummy byte array.
            return "snapshot".getBytes();
        });
    }

    public static void main(String[] args) {
        RingMotionSubscriber subscriber = new RingMotionSubscriber();
        Location location = new Location("Home");
        Camera camera = new Camera("Front Door");

        subscriber.onMotion(event -> {
            System.out.println("Motion detected: " + event);
            subscriber.getSnapshot(camera, location).thenAccept(snapshot -> {
                System.out.println("Snapshot received: " + new String(snapshot));
            });
        });

        // Simulate a motion event
        subscriber.publisher.submit("motion detected");
    }

    private static class MotionEventSubscriber implements Flow.Subscriber<String> {
        private final Consumer<String> consumer;

        public MotionEventSubscriber(Consumer<String> consumer) {
            this.consumer = consumer;
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
            subscription.request(Long.MAX_VALUE);
        }

        @Override
        public void onNext(String item) {
            consumer.accept(item);
        }

        @Override
        public void onError(Throwable throwable) {
            throwable.printStackTrace();
        }

        @Override
        public void onComplete() {
            System.out.println("Motion event stream completed");
        }
    }
}
