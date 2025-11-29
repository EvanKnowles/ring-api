package com.ring;

import java.util.Objects;

public class Camera {
    private final String id;
    private final String name;

    public Camera(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Camera camera = (Camera) o;
        return Objects.equals(id, camera.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
