package com.esmp.health;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.jdbc.core.JdbcTemplate;

class HealthServiceTest {

    @Test
    void reportsUpWhenDatabaseAnswers() {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        when(jdbc.queryForObject(anyString(), eq(Integer.class))).thenReturn(1);

        HealthResponse r = new HealthService(jdbc).check();

        assertTrue(r.isUp());
        assertEquals("UP", r.database());
    }

    @Test
    void reportsDownWhenDatabaseFails() {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        when(jdbc.queryForObject(anyString(), eq(Integer.class)))
            .thenThrow(new DataAccessResourceFailureException("connection refused"));

        HealthResponse r = new HealthService(jdbc).check();

        assertFalse(r.isUp());
        assertEquals("DOWN", r.database());
    }
}
