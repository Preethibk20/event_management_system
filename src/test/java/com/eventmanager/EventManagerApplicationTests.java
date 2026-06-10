package com.eventmanager;

import com.eventmanager.controller.EventController;
import com.eventmanager.model.Event;
import com.eventmanager.repository.EventRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EventController.class)
class EventManagerApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EventRepository eventRepository;

    @Test
    void shouldReturnAllEvents() throws Exception {
        Event event1 = Event.builder().id("1").name("React Workshop").category("Workshop").location("Bangalore").date("2026-06-20").build();
        Event event2 = Event.builder().id("2").name("AI/ML Seminar").category("Seminar").location("Mumbai").date("2026-06-22").build();

        Mockito.when(eventRepository.findAll()).thenReturn(Arrays.asList(event1, event2));

        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("React Workshop"))
                .andExpect(jsonPath("$[1].name").value("AI/ML Seminar"));
    }

    @Test
    void shouldReturnFilteredEvents() throws Exception {
        Event event = Event.builder().id("1").name("React Workshop").category("Workshop").location("Bangalore").date("2026-06-20").build();

        Mockito.when(eventRepository.findByCategory("Workshop")).thenReturn(Arrays.asList(event));

        mockMvc.perform(get("/api/events/filter").param("category", "Workshop"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("React Workshop"));
    }
}
