package com.esmp.health;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class HealthControllerTest {

    @Test
    void returns200WhenUp() throws Exception {
        HealthService service = mock(HealthService.class);
        when(service.check()).thenReturn(new HealthResponse("UP", "UP", Instant.now()));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new HealthController(service)).build();

        mvc.perform(get("/api/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("UP"))
            .andExpect(jsonPath("$.database").value("UP"));
    }

    @Test
    void returns503WhenDown() throws Exception {
        HealthService service = mock(HealthService.class);
        when(service.check()).thenReturn(new HealthResponse("DOWN", "DOWN", Instant.now()));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new HealthController(service)).build();

        mvc.perform(get("/api/health"))
            .andExpect(status().isServiceUnavailable())
            .andExpect(jsonPath("$.status").value("DOWN"));
    }
}
