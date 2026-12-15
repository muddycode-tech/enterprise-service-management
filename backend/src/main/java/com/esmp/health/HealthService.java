package com.esmp.health;

import java.time.Clock;
import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    private static final Logger log = LoggerFactory.getLogger(HealthService.class);

    private final JdbcTemplate jdbc;
    private final Clock clock;

    public HealthService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.clock = Clock.systemUTC();
    }

    public HealthResponse check() {
        Instant now = Instant.now(clock);
        try {
            Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
            boolean ok = one != null && one == 1;
            return new HealthResponse(ok ? "UP" : "DOWN", ok ? "UP" : "DOWN", now);
        } catch (Exception e) {
            log.warn("Database health check failed: {}", e.getClass().getSimpleName());
            return new HealthResponse("DOWN", "DOWN", now);
        }
    }
}
