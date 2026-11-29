package com.slowboard.global.health;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class HealthController {
    private final JdbcTemplate jdbcTemplate;
    private final Clock clock;

    public HealthController(JdbcTemplate jdbcTemplate, Clock clock) {
        this.jdbcTemplate = jdbcTemplate;
        this.clock = clock;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        String database = Integer.valueOf(1).equals(result) ? "UP" : "DOWN";
        return new HealthResponse("UP", database, LocalDateTime.now(clock));
    }
}
