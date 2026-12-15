package com.esmp.health;

import java.time.Instant;

public record HealthResponse(String status, String database, Instant timestamp) {
    public boolean isUp() {
        return "UP".equals(status);
    }
}
