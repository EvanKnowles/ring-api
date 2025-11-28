package com.ring;

import java.util.Objects;

public class Camera {
    private final String name;

    public Camera(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Camera camera = (Camera) o;
        return Objects.equals(name, camera.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
